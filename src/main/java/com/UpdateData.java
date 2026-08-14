package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class UpdateData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Student s=em.find(Student.class,11);
        if (s!=null)
        {
            s.setEmail("rahul@gmail.com");
            s.setName("rahul");
            em.merge(s);
        }
        et.begin();
        et.commit();
    }
}
