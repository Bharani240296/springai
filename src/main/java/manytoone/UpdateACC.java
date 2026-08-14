package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateACC {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        Account account=em.find(Account.class,1);
        if (account!=null){
            account.getBank().setBranch("chennai");
            account.getBank().setBname("sbi");
            em.merge(account);
        }
        et.begin();
        et.commit();
    }
}
