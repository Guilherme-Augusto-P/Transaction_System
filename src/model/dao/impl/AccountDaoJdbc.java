package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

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
        return null;
    }

    @Override
    public void transferMoney(Integer sourceAccountId, Integer targetAccountId, Double amount) {

    }
}
