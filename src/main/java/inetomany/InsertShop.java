package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

public class InsertShop {

    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("apple");

        EntityManager em = emf.createEntityManager();

        EntityTransaction et = em.getTransaction();

        et.begin();

        Product product1 = new Product();
        product1.setPname("Milk");
        product1.setPprice(30);

        Product product2 = new Product();
        product2.setPname("Curd");
        product2.setPprice(10);

        em.persist(product1);
        em.persist(product2);

        List<Product> productList1 = new ArrayList<>();
        productList1.add(product1);
        productList1.add(product2);

        Shop shop1 = new Shop();
        shop1.setShopname("Hap Daily");
        shop1.setAddress("Chennai");
        shop1.setProductList(productList1);

        em.persist(shop1);

        Product product3 = new Product();
        product3.setPname("Apple Juice");
        product3.setPprice(30);

        Product product4 = new Product();
        product4.setPname("Milk Shake");
        product4.setPprice(10);

        em.persist(product3);
        em.persist(product4);

        List<Product> productList2 = new ArrayList<>();
        productList2.add(product3);
        productList2.add(product4);

        Shop shop2 = new Shop();
        shop2.setShopname("KPN Fresh");
        shop2.setAddress("Chennai");
        shop2.setProductList(productList2);

        em.persist(shop2);

        Product product5 = new Product();
        product5.setPname("Brinjal");
        product5.setPprice(56);

        Product product6 = new Product();
        product6.setPname("Onion");
        product6.setPprice(40);

        em.persist(product5);
        em.persist(product6);

        List<Product> productList3 = new ArrayList<>();
        productList3.add(product5);
        productList3.add(product6);

        Shop shop3 = new Shop();
        shop3.setShopname("Reliance Fresh");
        shop3.setAddress("Chennai");
        shop3.setProductList(productList3);

        em.persist(shop3);

        et.commit();



        System.out.println("Data inserted successfully");
    }
}