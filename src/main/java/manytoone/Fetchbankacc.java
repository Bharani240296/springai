package manytoone;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Fetchbankacc {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        Account account=em.find(Account.class,1);
        if (account!=null){
            account.setBank(null);
            em.merge(account);
            System.out.println("Account has updated");
            em.remove(account);
            System.out.println("Account has deleted");
        }
        else
            System.out.println("Account not found");



        et.begin();
        et.commit();
    }
}
