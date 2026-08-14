package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class UpdatePrice {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Shop shop=em.find(Shop.class,1);
        if (shop!=null){
            System.out.println(shop.getShopid()+" "+shop.getAddress()+" "+shop.getShopname());
            List<Product> productList=shop.getProductList();
            if (productList!=null){
               productList.get(0).setPprice(78);
               em.merge(shop);
            }
        }
        else
            System.out.println("Invalid product");
et.begin();
et.commit();
    }
}
