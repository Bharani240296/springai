package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class DeleteOneShop {
    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("apple");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        Shop shop = em.find(Shop.class, 1);

        if (shop != null) {

            System.out.println(shop.getShopid()+" " + shop.getShopname()+" " + shop.getAddress());

            List<Product> products = shop.getProductList();

            for (Product product : products) {

                System.out.println( product.getPid()+" " + product.getPname()+ " " + product.getPprice());
            }
            for (Product product : products) {
                em.remove(product);
            }
            em.remove(shop);


            System.out.println("Shop and products deleted successfully");

        } else {

            System.out.println("Shop not found");
        }

        et.begin();
        et.commit();
    }
}
