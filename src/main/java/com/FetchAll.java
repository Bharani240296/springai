package com;

import javax.persistence.*;
import java.util.List;

public class FetchAll {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Query q=em.createQuery("select st from Student st");
        List<Student> st1=q.getResultList();
        for (Student s:st1)
        {
            System.out.println(s.getName()+" "+s.getMarks()+" "+s.getEmail()+" "+s.getStudid());
        }
        Query q1=em.createQuery("select st from Student st WHERE st.marks>90");
        List<Student> st2=q1.getResultList();
        for (Student s:st2){
            System.out.println(s.getName()+" "+s.getMarks()+" "+s.getEmail()+" "+s.getStudid());
        }

        Query q2=em.createQuery("select st from Student st where st.marks>?1");
        q2.setParameter(1,90.0);
        List<Student> st3=q2.getResultList();
        for (Student s:st3){
            System.out.println(s.getName()+" "+s.getMarks()+" "+s.getEmail()+" "+s.getStudid());
        }

        et.begin();
        et.commit();
    }
}
