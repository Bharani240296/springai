package task2;

import task.Employee;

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
        EmployeeTable emp=new EmployeeTable();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the empid");
        emp.setEmpId(sc.nextInt());
        System.out.println("Enter the empname");
        emp.setName(sc.next());
        System.out.println("Enter the empemail");
        emp.setEmaill(sc.next());
        System.out.println("Enter the empphone");
        emp.setPhoneNo(sc.nextLong());
        System.out.println("Enter the empgender");
        emp.setGender(sc.next());
        System.out.println("Enter the empSal");
        emp.setSalary(sc.nextDouble());
        em.persist(emp);
        et.begin();
        et.commit();
    }
}
