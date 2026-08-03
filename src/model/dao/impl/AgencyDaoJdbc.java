package model.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import model.dao.AgencyDao;
import model.db.DB;
import model.db.DbException;
import model.entities.Agency;

public class AgencyDaoJdbc implements AgencyDao{
    
    private Connection conn;

    public AgencyDaoJdbc(Connection conn) {
        this.conn = conn;
    }

    @Override
    public void insert(Agency obj) {

        PreparedStatement st = null;
        ResultSet rs = null;
        
        try {

            st = conn.prepareStatement(
                "INSERT INTO agency (Name) " +
                "VALUES (?) ",
                Statement.RETURN_GENERATED_KEYS
            );

            st.setString(1, obj.getName());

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
    public void update(Agency obj) {

        PreparedStatement st = null;

        try {

            st = conn.prepareStatement(
            "UPDATE agency " +
            "SET NAME = ? WHERE Id = ? "
            );

            st.setString(1, obj.getName());
            st.setInt(2, obj.getId());

            st.executeUpdate();
        }
        catch(SQLException e) {
            throw new DbException(e.getMessage());
        }
        finally{
            DB.closeStatement(st);
        }
    }

    @Override
    public void deleteById(Integer id) {

        PreparedStatement st = null;

        try {

            st = conn.prepareStatement(
                "DELETE FROM agency " +
                "WHERE Id = ? "
            );

            st.setInt(1, id);

            if (id != null) {
                st.executeUpdate();
            } else {
                System.out.println("Id not found.");
            }
        }
        catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
        finally {
            DB.closeStatement(st);
        }
    }

    @Override
    public Agency findById(Integer id) {

        PreparedStatement st = null;
        ResultSet rs = null;

        try {
            st = conn.prepareStatement(
                "SELECT * FROM agency WHERE id = ? "
            );

            st.setInt(1, id);

            rs = st.executeQuery();

            if (rs.next()) {

                Agency agen = new Agency();
                agen.setId(rs.getInt("Id"));
                agen.setName(rs.getString("Name"));

                return agen;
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
    public List<Agency> findAll() {

        PreparedStatement st = null;
        ResultSet rs = null;

        List<Agency> list = new ArrayList<>();

        try {

            st = conn.prepareStatement(
                "SELECT * FROM agency ORDER BY Name "
            );

            rs = st.executeQuery();

            while (rs.next()) {
                Agency agen = new Agency();

                agen.setId(rs.getInt("Id"));
                agen.setName(rs.getString("Name"));

                list.add(agen);
            }
        }
        catch (SQLException e) {
            throw new DbException(e.getMessage());
        }
        finally{
            DB.closeStatement(st);
            DB.closeResultSet(rs);
        }

        return list;
    }
}
