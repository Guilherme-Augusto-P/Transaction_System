package application;

import java.util.List;

import model.dao.AgencyDao;
import model.dao.impl.DaoFactory;
import model.entities.Agency;

public class Program2 {
    
    public static void main(String[] args) {
        
        AgencyDao agencyDao = DaoFactory.createAgencyDao();

        System.out.println("==== Test Insert ====");

        Agency newAgency = new Agency(null, "Spencer Agency");
        agencyDao.insert(newAgency);
        System.out.println("Insert with Success! New id: " + newAgency.getId());

        System.out.println("");

        System.out.println("====Test AgencyUpdate ====");

        Agency agencyUpdate = agencyDao.findById(3);
        agencyUpdate.setName("Agência Atualizada");
        agencyDao.update(agencyUpdate);

        System.out.println("");

        System.out.println("==== Test Delete ====");
        agencyDao.deleteById(3);
        System.out.println("Delted!");

        System.out.println("");

        System.out.println("==== Test FindById ====");

        Agency agen = agencyDao.findById(1);
        System.out.println(agen);

        System.out.println("");
        
        System.out.println("==== Test FindAll ====");

        List<Agency> list = agencyDao.findAll();
        for(Agency obj : list) {
            System.out.println(obj);
        }
    }
}
