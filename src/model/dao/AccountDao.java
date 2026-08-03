package model.dao;

import java.util.List;

import model.entities.Account;
import model.entities.Agency;

public interface AccountDao {
    
    void insert(Account obj);
    Account findById(Integer id);

    List<Account> findByAgency(Agency agency);

    void transferMoney(Integer sourceAccountId, Integer targetAccountId, Double amount);
}