package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.dao.AccountDao;
import model.db.DB;
import model.db.DbException;
import model.entities.Account;
import model.entities.Agency;

public class AccountDaoJdbc implements AccountDao{
    
    private Connection conn;

    public AccountDaoJdbc(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Account obj) {

        PreparedStatement st = null;
        ResultSet rs = null;
        
        try {

            st = conn.prepareStatement(
                "INSERT INTO account " +
                "(Owner, Balance, AgencyId) " + 
                "Values (?, ?, ?) ",
                Statement.RETURN_GENERATED_KEYS
            );

            st.setString(1, obj.getOwner());
            st.setDouble(2, obj.getBalance());
            st.setInt(3, obj.getAgency().getId());

            int rowsAffected = st.executeUpdate();
            rs = st.getGeneratedKeys();

            if (rowsAffected > 0){
                if (rs.next()) {
                    int id = rs.getInt(1);
                    obj.setId(id);
                }
                
            }
            else {
                throw new DbException("Unexpected Error! No rows Affected");
            }
        } catch (SQLException e) {
            throw new DbException(e.getMessage());
        } finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }
    }

    @Override
    public Account findById(Integer id) {

        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            st = conn.prepareStatement(
                "SELECT account.*, agency.Name as AgencyName " +
                "FROM account INNER JOIN agency " + 
                "ON account.AgencyId = agency.Id " +
                "WHERE account.id = ? "
            );

            st.setInt(1, id);

            rs = st.executeQuery();

            if (rs.next()) {

                Agency agen = new Agency();
                agen.setId(rs.getInt("Id"));
                agen.setName(rs.getString("AgencyName"));

                Account acc = new Account();
                acc.setId(rs.getInt("Id"));
                acc.setOwner(rs.getString("Owner"));
                acc.setBalance(rs.getDouble("Balance"));
                acc.setAgency(agen);

                return acc;
            }

            return null;
        } 
        catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

    }

    @Override
    public List<Account> findByAgency(Agency agency) {

        PreparedStatement st = null;
        ResultSet rs = null;
        List<Account> list = new ArrayList<>();
        Map<Integer, Agency> map = new HashMap<>();

        try {

            st = conn.prepareStatement(
                "SELECT account.*, agency.Name as AgencyName " +
                "FROM account INNER JOIN agency " +
                "ON account.AgencyId = agency.Id " +
                "WHERE agency.Id = ? " + 
                "ORDER BY account.Owner "
            );

            st.setInt(1, agency.getId());
            rs = st.executeQuery();

            while(rs.next()) {

                Agency agen = map.get(rs.getInt("AgencyId"));
                if (agen == null) {

                    agen = new Agency();
                    agen.setId(rs.getInt("AgencyId"));
                    agen.setName(rs.getString("AgencyName"));

                    map.put(rs.getInt("AgencyId"), agen);
                }

                Account acc = new Account();
                acc.setId(rs.getInt("Id"));
                acc.setOwner(rs.getString("Owner"));
                acc.setBalance(rs.getDouble("Balance"));
                acc.setAgency(agen);

                list.add(acc);
            }

            
        }
        catch(SQLException e) {
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

        return list;
    }

    @Override
    public void transferMoney(Integer sourceAccountId, Integer targetAccountId, Double amount) {

        PreparedStatement stSaque = null;
        PreparedStatement stDeposito = null;

        try {
            conn.setAutoCommit(false);

            stSaque = conn.prepareStatement(
                "UPDATE account SET " + 
                "Balance = Balance - ? WHERE Id = ? "
            );            

            stSaque.setDouble(1, amount);
            stSaque.setInt(2, sourceAccountId);

            stSaque.executeUpdate();

            stDeposito = conn.prepareStatement(
                "UPDATE account SET " + 
                "Balance = Balance + ? WHERE Id = ? "
            );

            stDeposito.setDouble(1, amount);
            stDeposito.setInt(2, targetAccountId);

            stDeposito.executeUpdate();

            conn.commit();

        }
        catch (SQLException e) {
            try {
                conn.rollback();
            } catch (Exception rollback) {
                rollback.getMessage();
                System.out.println(rollback);
            }

            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(stDeposito);
            DB.closeStatement(stSaque);
        }
    }
}
