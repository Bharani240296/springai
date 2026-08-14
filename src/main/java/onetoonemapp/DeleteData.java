package onetoonemapp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();


        Car car=em.find(Car.class,1);
        if (car!=null){
            System.out.println();
            Engine en= car.getEng();
            System.out.println(car.getCid()+" "+car.getCost()+" "+car.getBrand()+"  " +en.getEid()+" "+en.getType()+" "+en.getCc());
            em.remove(car);
            em.remove(en);

        }
        else {
            System.out.println("data not found");
        }
        et.begin();
        et.commit();
    }
}
