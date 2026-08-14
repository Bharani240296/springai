package task2;

import task.Employee;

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
        EmployeeTable emp=em.find(EmployeeTable.class,sc.nextInt());
        if (emp!=null)
        {
            System.out.println(emp.getName()+" "+" "+emp.getEmpId()+" "+emp.getPhoneNo()+" "+emp.getEmaill()+" "+emp.getGender()+" "+emp.getSalary());
        }
        else
            System.out.println("data not present");
        et.begin();
        et.commit();
    }
}
