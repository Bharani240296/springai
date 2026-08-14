package inetomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class FindData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();

        Product product=em.find(Product.class,1);
        if (product!=null){
            System.out.println(product.getPid()+" "+ product.getPprice()+" "+product.getPname());
        }
        else
            System.out.println("Invalid product");

        Shop shop=em.find(Shop.class,1);
        if (shop!=null){
            System.out.println(shop.getShopid()+" "+shop.getAddress()+" "+shop.getShopname());
            List<Product> productList=shop.getProductList();
            if (productList!=null){
                for (Product product1:productList){
                    System.out.println(product1.getPid()+" "+product1.getPname()+" "+ product1.getPprice());
                }
            }
        }
        else
            System.out.println("Invalid product");



        et.begin();
        et.commit();
    }
}
