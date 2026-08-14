package com;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

/**
 * Hello world!
 *
 */
public class App 
{
    /*
     * 3 imp objects :all 3 are interfaces present in javax.persistence pkg
     * 1.EntityManagerFactory :1st and 2nd step of jdbc
     * 	call createEntityManagerFactory() : present in Persistence class
     * static method
     *
     * 2.EntityManager :3rd step---createstatement & writing query(use inbuilt methods)
     * 	call createEntityManager() : present in EntityManagerFactory
     * non static method
     *
     * 3.EntityTransaction : 4th and 5th step
     * 	call getTransaction() : present in EntityManager
     * non static
     * methods of EntityTransaction
     * 1.begin() : start the execution
     * 2.commit() : save all changes
     *
     * Entity Class : class which is used to create a table
     * To create table we need to create Entity class
     *  Rules
     * 1.class must annotated with @Entity
     * 2.class should be public non abstract class
     * 3.class must have zero arg/default constructor
     * 4.declare data members in class=which will be columns of table
     * 5. to declare primary key use @Id annotation
     * 6.for all data members generate getter and setter methods
     *
     */
    public static void main( String[] args ){

        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        et.begin();
        et.commit();
    }

}
