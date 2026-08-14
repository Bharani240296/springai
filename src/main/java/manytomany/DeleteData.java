package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class DeleteData {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();
        Students student = em.find(Students.class, 1);

        if (student != null) {
            student.setCoursesList(null);
            em.remove(student);
        }

        et.begin();
        et.commit();


    }
}
