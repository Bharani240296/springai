package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Updatebankacc {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        Account account=em.find(Account.class,2);
        if (account!=null){
            account.setBalance(5000.96);
            em.merge(account);
        }
        else
            System.out.println("Account no not found");
        et.begin();
        et.commit();
    }
}
