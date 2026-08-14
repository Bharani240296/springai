package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.io.ByteArrayInputStream;
import java.util.Scanner;

public class DeleteData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Scanner sc=new Scanner(System.in);
        Student s=em.find(Student.class,sc.nextInt());
        if (s!=null){
            em.remove(s);
        }
        else
            System.out.println("No records are presented");
        et.begin();
        et.commit();

    }
}
