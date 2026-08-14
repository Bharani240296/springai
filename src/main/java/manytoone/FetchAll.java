package manytoone;

import javax.persistence.*;
import java.util.List;

public class FetchAll {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et=em.getTransaction();

        Query query= em.createQuery("select acc from Account acc");
        List<Account> accountList =query.getResultList();
if (accountList!=null){
    for (Account account:accountList)
    {
        System.out.println(account.getAid()+" "+account.getBank()+" "+account.getBalance()+"" +
                " "+account.getBank().getBname()+" "+account.getBank().getBranch());
    }
}


        et.begin();
        et.commit();
    }
}
