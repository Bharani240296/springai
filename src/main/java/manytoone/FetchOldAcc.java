package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class FetchOldAcc {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        Bank bank=em.find(Bank.class,1);
        if (bank!=null) {
            Account acc1 = new Account();
            acc1.setAname("rahul");
            acc1.setBalance(2000.00);
            acc1.setBank(bank);
            em.persist(acc1);
            Account acc2 = new Account();
            acc2.setAname("suriya");
            acc2.setBalance(2000.00);
            acc2.setBank(bank);
            em.persist(acc2);

        }

        else
            System.out.println("bank not found");
        et.begin();
        et.commit();
    }
}
