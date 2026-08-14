package task2;


import javax.persistence.*;
import java.util.List;
import java.util.Scanner;

public class FetchAll {
    public static void main(String[] args) {
        EntityManagerFactory emf= Persistence.createEntityManagerFactory("apple");
        EntityManager em= emf.createEntityManager();
        EntityTransaction et= em.getTransaction();
        Scanner sc=new Scanner(System.in);
        Query q=em.createQuery("select emp from EmployeeTable emp");
        List<EmployeeTable> st1=q.getResultList();
        for (EmployeeTable s:st1){
            System.out.println(s.getName()+" "+s.getGender()+" "+s.getEmpId()+" "+s.getPhoneNo()+" "+s.getEmaill()+" "+s.getSalary());
        }


        Query q2=em.createQuery("select et from EmployeeTable et where et.salary>?1");
        System.out.println("Enter the empsal");
        q2.setParameter(1,sc.nextDouble());
        List<EmployeeTable> st3=q2.getResultList();
        for (EmployeeTable s:st3){
            System.out.println(s.getName()+" "+s.getGender()+" "+s.getEmpId()+" "+s.getPhoneNo()+" "+s.getEmaill()+" ");
        }
        Query q3=em.createQuery("select et from EmployeeTable et where et.gender=?1");
        System.out.println("Enter the empgender");
        q3.setParameter(1,sc.next());
        List<EmployeeTable> st4=q3.getResultList();
        for (EmployeeTable s:st4){
            System.out.println(s.getName()+" "+" "+s.getEmpId()+" "+s.getPhoneNo()+" "+s.getEmaill()+" ");
        }
        Query q4 = em.createQuery(
                "select et from EmployeeTable et where et.phoneNo=?1 and et.emaill=?2"
        );
        System.out.println("Enter the empphoneno");
        q4.setParameter(1,sc.nextLong());
        System.out.println("Enter the empemail");
        q4.setParameter(2,sc.next());
        List<EmployeeTable> st5=q4.getResultList();
        for (EmployeeTable s:st5){
            System.out.println(s.getName()+" "+" "+s.getEmpId()+" "+s.getPhoneNo()+" "+s.getEmaill()+" ");
        }
        et.begin();
        et.commit();
    }
    }

