package application;

import java.util.List;

import model.dao.AccountDao;
import model.dao.impl.DaoFactory;
import model.entities.Account;
import model.entities.Agency;

public class Program {
    
    public static void main(String[] args) {

        AccountDao accountDao = DaoFactory.createAccountDao();

        System.out.println("==== Teste Insert ====");

        Agency agency = new Agency(1, null);
        Account newAccount = new Account(null, "Sherry Birkin", 7000.00, agency);
        
        //accountDao.insert(newAccount);

        System.out.println("Inserido com sucesso! novo ID: " + newAccount.getId());

        System.out.println("=== Teste FindById ====");

        Account acc = accountDao.findById(5);
        System.out.println(acc);

        System.out.println("==== Teste FindByAgency ====");

        Agency agen = new Agency(1, null);
        List<Account> list = accountDao.findByAgency(agen);

        for (Account obj : list) {
            System.out.println(obj);
        }
    }
}
