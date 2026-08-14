package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateDur {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Students student = em.find(Students.class, 1);

        if (student != null && !student.getCoursesList().isEmpty()) {
            Courses course = student.getCoursesList().get(0);
            course.setDuration(60);
            System.out.println("Course duration updated success");
        }
        else {
            System.out.println("course not found.");
        }
        et.begin();
        et.commit();

    }
}
