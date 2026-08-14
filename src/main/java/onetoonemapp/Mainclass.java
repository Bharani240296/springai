package onetoonemapp;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Mainclass {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();


        Engine eng2 = new Engine();
        eng2.setEid(102);
        eng2.setType("Diesel");
        eng2.setCc(1500);
        em.persist(eng2);

        Car car2 = new Car();
        car2.setCid(2);
        car2.setBrand("Hyundai");
        car2.setCost(1800000);
        car2.setEng(eng2);
        em.persist(car2);



        Engine eng3 = new Engine();
        eng3.setEid(103);
        eng3.setType("Electric");
        eng3.setCc(0);
        em.persist(eng3);

        Car car3 = new Car();
        car3.setCid(3);
        car3.setBrand("Tesla");
        car3.setCost(5000000);
        car3.setEng(eng3);
        em.persist(car3);


        Engine eng4 = new Engine();
        eng4.setEid(104);
        eng4.setType("Hybrid");
        eng4.setCc(1200);
        em.persist(eng4);

        Car car4 = new Car();
        car4.setCid(4);
        car4.setBrand("Toyota");
        car4.setCost(2500000);
        car4.setEng(eng4);
        em.persist(car4);

        Engine eng5 = new Engine();
        eng5.setEid(105);
        eng5.setType("Petrol");
        eng5.setCc(2000);
        em.persist(eng5);

        Car car5 = new Car();
        car5.setCid(5);
        car5.setBrand("BMW");
        car5.setCost(4500000);
        car5.setEng(eng5);
        em.persist(car5);

        Engine eng6 = new Engine();
        eng6.setEid(106);
        eng6.setType("Petrol");
        eng6.setCc(1000);
        em.persist(eng6);

        Car car6 = new Car();
        car6.setCid(6);
        car6.setBrand("wagnor");
        car6.setCost(2000000);
        car6.setEng(eng6);
        em.persist(car6);
        et.begin();
        et.commit();
    }
}
