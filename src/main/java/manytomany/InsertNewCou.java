package manytomany;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
public class InsertNewCou {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("apple");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Students student = em.find(Students.class, 1);
        Courses course = new Courses();
        course.setCname("Spring Boot");
        course.setDuration(45);
        em.persist(course);
        student.getCoursesList().add(course);
        et.begin();

        et.commit();
    }
}
