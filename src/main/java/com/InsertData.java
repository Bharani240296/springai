package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class InsertData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Student s=new Student();
        Scanner sc=new Scanner(System.in);
        int id= sc.nextInt();
        String name=sc.next();
        String email= sc.next();
        Double mark=sc.nextDouble();
        System.out.println("Enter the ids: "+id);
        System.out.println("Enter the name: "+name);
        System.out.println("Enter the email: "+email);
        System.out.println("Enter the mark: "+mark);
        s.setStudid(id);
        s.setName(name);
        s.setEmail(email);
        s.setMarks(mark);
        em.persist(s);
        et.begin();
        et.commit();
    }
}
