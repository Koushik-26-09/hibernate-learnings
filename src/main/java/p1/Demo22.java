package p1;

import java.text.SimpleDateFormat;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo22 {
    public static void main(String[] args) {
        System.out.println("Program starts");
        Configuration conf=new Configuration();
        conf.configure("hibernate.cfg.xml");
        SessionFactory factory=conf.buildSessionFactory();
        Session session=factory.openSession();
        Transaction tx=session.beginTransaction();

        List<SalaryEntity> list=session.createQuery("from SalaryEntity", SalaryEntity.class).list();

        SimpleDateFormat month=new SimpleDateFormat("MMMM");

        for (SalaryEntity se:list) {
            String empid=se.getEmp().getEmpid();
            String empname=se.getEmp().getEmpfname();
            String salaryid=se.getSalaryid();
            long salary=se.getSalary();

            System.out.println();
            
            System.out.println("---------------------");
            System.out.printf("%-6s %-18s%n", empid, empname);
            
            String monthName = month.format(se.getDos());
            System.out.printf("%-6s %-10s %-8d%n", salaryid, monthName, salary);
           
        }

        tx.commit();
        session.close();
        System.out.println("Program ends");
    }
}
