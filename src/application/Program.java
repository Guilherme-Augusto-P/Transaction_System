package application;

import model.dao.AccountDao;
import model.dao.impl.DaoFactory;
import model.entities.Account;
import model.entities.Agency;

public class Program {
    
    public static void main(String[] args) {
        
        System.out.println("==== Teste Insert ====");

        AccountDao accountDao = DaoFactory.createAccountDao();

        Agency agency = new Agency(1, null);
        Account newAccount = new Account(null, "Sherry Birkin", 7000.00, agency);
        
        accountDao.insert(newAccount);

        System.out.println("Inserido com sucesso! novo ID: " + newAccount.getId());
    }
}
