package manytomany;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.ArrayList;
import java.util.List;

public class MainClass {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Courses c1=new Courses();
        c1.setCname("core java");
        c1.setDuration(50);
        em.persist(c1);

        Courses c2=new Courses();
        c2.setCname("advanced java ");
        c2.setDuration(55);
        em.persist(c2);


        Courses c3 =new Courses();
        c3.setCname("sql  ");
        c3.setDuration(55);
        em.persist(c3);
List<Courses> coursesList=new ArrayList<>();
coursesList.add(c1);
        coursesList.add(c2);
        coursesList.add(c3);

        Students st=new Students();
        st.setSname("Ravi");
        st.setPhono(9865896569l);
        st.setCoursesList(coursesList);
        em.persist(st);




        et.begin();
        et.commit();
    }
}
