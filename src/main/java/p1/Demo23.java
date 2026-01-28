package p1;

import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo23 {
    public static void main(String[] args) {
        System.out.println("Program starts");
        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");
        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        System.out.println("Enter the Employee Id:");
        String empId = Read.sc.nextLine();

        EmployeeEntity emp = session.get(EmployeeEntity.class,empId);
        SimpleDateFormat month=new SimpleDateFormat("MMMM");
        if (emp != null) {
           

            List<SalaryEntity> salaries=session.createQuery(
                "from SalaryEntity s where s.emp.empid = :empid", SalaryEntity.class)
                .setParameter("empid", empId)         
                .list();
            System.out.println(emp.getEmpid() + " " + emp.getEmpfname());

            for (SalaryEntity se:salaries) {
                System.out.println(se.getSalaryid() + " " + se.getSalary() + "  " +month.format(se.getDos()) );
            }
        } else {
            System.out.println("No employee found with ID: " + empId);
        }

        tx.commit();
        session.close();
        factory.close();
        System.out.println("Program ends");
    }
}
