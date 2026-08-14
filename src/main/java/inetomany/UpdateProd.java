package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class UpdateProd {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();

        Product product=new Product();
        product.setPname("ice cream");
        product.setPprice(30);
        em.persist(product);

        Shop shop=em.find(Shop.class,1);
        List<Product> productList=shop.getProductList();
        productList.add(product);
        shop.setProductList(productList);
        em.merge(shop);
        et.begin();
        et.commit();
    }
}
