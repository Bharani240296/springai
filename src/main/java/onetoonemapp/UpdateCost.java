package onetoonemapp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateCost {

    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();

        Car car=em.find(Car.class,2);
        if (car!=null){
            car.setCost(2696585);
            System.out.println(car.getCid()+" "+car.getCost()+" "+car.getBrand());
            Engine en= car.getEng();
            System.out.println(en.getEid()+" "+en.getType()+" "+en.getCc());
            en.setCc(1300);
            System.out.println(en.getEid()+" "+en.getType()+" "+en.getCc());

        }
        else {
            System.out.println("Data not found");
        }
        et.begin();
        et.commit();
    }
}
