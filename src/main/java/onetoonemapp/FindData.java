package onetoonemapp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class FindData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();

        Engine e=em.find(Engine.class,101);
        if (e!=null){
            System.out.println(e.getEid()+" "+e.getType()+" "+e.getCc());
        }
        else {
            System.out.println("data nt found");
        }

        Car car=em.find(Car.class,1);
        if (car!=null){
            System.out.println(car.getCid()+" "+car.getCost()+" "+car.getBrand());
            Engine en= car.getEng();
            System.out.println(en.getEid()+" "+en.getType()+" "+en.getCc());
        }

        et.begin();
        et.commit();
    }
}
