package task2;

import task.Employee;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import java.util.Scanner;

public class UpdateData {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the empId");
        EmployeeTable emp=em.find(EmployeeTable.class,sc.nextInt());
        if (emp!=null)
        {
            emp.setSalary(3458589.78);
            em.merge(emp);
        }
        else
            System.out.println("data not present");
        et.begin();
        et.commit();
    }
}
