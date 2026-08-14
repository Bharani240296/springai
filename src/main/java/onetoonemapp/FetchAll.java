package onetoonemapp;

import com.Student;

import javax.persistence.*;
import java.util.List;

public class FetchAll {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Query q=em.createQuery("select car from Car car");
        List<Car> cars=q.getResultList();
        for (Car ca:cars){
            Engine en= ca.getEng();
            System.out.println(ca.getCid()+" "+ca.getCost()+" "+ca.getBrand()+" "+en.getEid()+
                    " "+en.getCc()+" "+en.getType());

        }

        et.begin();
        et.commit();
    }
}
