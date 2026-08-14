package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class MainClass {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();

        Bank b=new Bank();
        b.setBname("IOB");
        b.setBranch("Metro");
        em.persist(b);

        Account a1=new Account();
        a1.setAname("ramurali");
        a1.setBalance(1000.00);
        a1.setBank(b);
        em.persist(a1);

        Account a2=new Account();
        a2.setAname("meena");
        a2.setBalance(100.00);
        a2.setBank(b);
        em.persist(a2);



        et.begin();
        et.commit();
    }
}
