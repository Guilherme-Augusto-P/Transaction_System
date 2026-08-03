package model.dao.impl;

import model.dao.AccountDao;
import model.db.DB;

public class DaoFactory {
    
    public static AccountDao createAccountDao() {
        return new AccountDaoJdbc(DB.getConnection());
    }   
}
