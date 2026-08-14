package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateShop {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();

        Shop shop=em.find(Shop.class,1);
        shop.setShopname("D mart");
        shop.setAddress("Trichy");
        em.merge(shop);
        et.begin();
        et.commit();
    }
}
