package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Product product=new Product();
        product.setPname("cookies");
        product.setPprice(30);
        em.persist(product);

        Product product1=new Product();
        product1.setPname("cake");
        product1.setPprice(60);
        em.persist(product1);

        Shop shop=new Shop();
        shop.setAddress("chennai");
        shop.setShopname("Jio mart");

        List<Product> productList=new ArrayList<>();
        productList.add(product);
        productList.add(product1);

        shop.setProductList(productList);
        em.persist(shop);



        et.begin();
        et.commit();
    }
}
