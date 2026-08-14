package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.List;

public class FetchAll {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et=em.getTransaction();
        List<Students> students = em.createQuery(
                        "select s from Students s", Students.class)
                .getResultList();

        for (Students s : students) {

            System.out.println( s.getSid()+" " + s.getSname()+" " + s.getPhono());


            for (Courses c : s.getCoursesList()) {
                System.out.println(c.getCid()+"  " + c.getCname()+" " + c.getDuration());
            }

        }

        et.begin();
        et.commit();
    }
}
