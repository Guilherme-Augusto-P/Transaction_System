package model.dao;

import java.util.List;

import model.entities.Agency;

public interface AgencyDao {
    
    void insert(Agency obj);
    void update(Agency obj);
    void deleteById(Integer id);
    Agency findById(Integer id);
    List<Agency> findAll();
}
