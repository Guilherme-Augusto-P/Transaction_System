package application;

import java.util.List;

import model.dao.AccountDao;
import model.dao.impl.DaoFactory;
import model.entities.Account;
import model.entities.Agency;

public class Program {
    
    public static void main(String[] args) {

        AccountDao accountDao = DaoFactory.createAccountDao();

        System.out.println("==== Test Insert ====");

        Agency agency = new Agency(2, null);
        Account newAccount = new Account(null, "Chris Redfield", 20000.00, agency);
        
        //accountDao.insert(newAccount);

        System.out.println("Insert with Success! new ID: " + newAccount.getId());

        System.out.println("=== Teste FindById ====");

        Account acc = accountDao.findById(5);
        System.out.println(acc);

        System.out.println("==== Teste FindByAgency ====");

        Agency agen = new Agency(1, null);
        List<Account> list = accountDao.findByAgency(agen);

        for (Account obj : list) {
            System.out.println(obj);
        }

        System.out.println("==== Teste TranferMoney ====");

        System.out.println("===Before===");
        Account acc1 = accountDao.findById(1);
        Account acc2 = accountDao.findById(3);
        System.out.println(acc1);
        System.out.println(acc2);

        accountDao.transferMoney(acc1.getId(), acc2.getId(), 2000.00);

        System.out.println("===After===");
        acc1 = accountDao.findById(1);
        acc2 = accountDao.findById(3);
        System.out.println(acc1);
        System.out.println(acc2);
    }
}
