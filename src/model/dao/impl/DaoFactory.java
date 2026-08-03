package model.dao.impl;

import model.dao.AccountDao;
import model.dao.AgencyDao;
import model.db.DB;

public class DaoFactory {
    
    public static AccountDao createAccountDao() {
        return new AccountDaoJdbc(DB.getConnection());
    }   

    public static AgencyDao createAgencyDao() {
    return new AgencyDaoJdbc(DB.getConnection());
    }
}
