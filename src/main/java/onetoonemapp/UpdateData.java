package onetoonemapp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Car car=em.find(Car.class,3);
        if (car!=null){
            System.out.println(car.getCid()+" "+car.getCost()+" "+car.getBrand());
            car.setCost(3500736);
            em.merge(car);
            System.out.println(car.getCid()+" "+car.getCost()+" "+car.getBrand());
        }
        else {
            System.out.println("Data not found");
        }
        et.begin();
        et.commit();
    }
}
