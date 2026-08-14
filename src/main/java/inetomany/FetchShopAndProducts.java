package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class FetchShopAndProducts {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("apple");

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        List<Shop> shopList =
                em.createQuery("SELECT s FROM Shop s")
                        .getResultList();

        for (Shop shop : shopList) {

            System.out.println(shop.getShopid()+" "+ shop.getShopname()+" "+ shop.getAddress());
            List<Product> products = shop.getProductList();

            for (Product product : products) {

                System.out.println(product.getPid()+" " + product.getPname()+" " + product.getPprice());
            }
        }
et.begin();
        et.commit();

    }
}