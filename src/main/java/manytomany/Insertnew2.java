package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Insertnew2 {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();


        Courses coreJava = em.find(Courses.class, 3);
        Courses advancedJava = em.find(Courses.class, 4);
        Courses sql = em.find(Courses.class, 5);
        Students student = new Students();
        student.setSname("Ravi");
        student.setPhono(9876543210L);
        student.getCoursesList().add(coreJava);
        student.getCoursesList().add(advancedJava);
        student.getCoursesList().add(sql);

        em.persist(student);
        et.begin();

        et.commit();

    }
}
