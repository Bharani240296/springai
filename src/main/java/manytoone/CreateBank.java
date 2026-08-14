package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class CreateBank {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();

        Bank b1 = new Bank();
        b1.setBname("SBI");
        b1.setBranch("Chennai");

        Bank b2 = new Bank();
        b2.setBname("HDFC");
        b2.setBranch("Bangalore");

        Bank b3 = new Bank();
        b3.setBname("ICICI");
        b3.setBranch("Hyderabad");

        Account a1 = new Account();
        a1.setAname("Arun");
        a1.setBalance(5000);
        a1.setBank(b1);

        Account a2 = new Account();
        a2.setAname("Kumar");
        a2.setBalance(7000);
        a2.setBank(b1);

        Account a3 = new Account();
        a3.setAname("Rahul");
        a3.setBalance(8000);
        a3.setBank(b2);

        Account a4 = new Account();
        a4.setAname("David");
        a4.setBalance(9000);
        a4.setBank(b2);

        Account a5 = new Account();
        a5.setAname("Vijay");
        a5.setBalance(10000);
        a5.setBank(b3);

        Account a6 = new Account();
        a6.setAname("Ajay");
        a6.setBalance(12000);
        a6.setBank(b3);


        em.persist(b1);
        em.persist(b2);
        em.persist(b3);

        em.persist(a1);
        em.persist(a2);
        em.persist(a3);
        em.persist(a4);
        em.persist(a5);
        em.persist(a6);
        et.begin();

        et.commit();
    }
    }
