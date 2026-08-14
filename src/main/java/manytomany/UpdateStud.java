package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateStud {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Students s = em.find(Students.class, 1);

        if (s != null) {
            System.out.println( s.getSid()+ " " + s.getSname()+"  " + s.getPhono());
            for (Courses c : s.getCoursesList()) {
                System.out.println( c.getCid()+" " + c.getCname()+" " + c.getDuration());
            }
            s.setSname("Rahul Kumar");

            System.out.println("Student name updated success");
        } else {
            System.out.println("Student not found");
        }
        et.begin();
        et.commit();
    }
}
