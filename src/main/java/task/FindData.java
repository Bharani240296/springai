package task;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class FindData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the empId");
        Employee emp=em.find(Employee.class,sc.nextInt());
        if (emp!=null)
        {
            System.out.println(emp.getName()+"  "+emp.getEmaill()+" "+emp.getPhoneNo());
        }
        else
            System.out.println("data not present");
        et.begin();
        et.commit();
    }
}
