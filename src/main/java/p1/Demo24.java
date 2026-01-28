package p1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo24 {
    public static void main(String[] args) {
        System.out.println("Program starts");
        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");
        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

       
        System.out.print("Enter Employee Id: ");
        String empId = Read.sc.nextLine();
        
        EmployeeEntity emp = session.get(EmployeeEntity.class, empId);

        if (emp != null) {
            System.out.println("Employee found: " + emp.getEmpfname());

            System.out.print("Enter Qualification Ids (comma separated): ");
            String[] qids = Read.sc.nextLine().split(",");

            List<QualificationEntity> qualList = new ArrayList<>();
            for (String qid : qids) {
                qid = qid.trim();
                QualificationEntity q = session.get(QualificationEntity.class, qid);
                if (q != null) {
                    qualList.add(q);
                    System.out.println("Added qualification: " + q.getQname());
                } else {
                    System.out.println("Qualification not found: " + qid);
                }
            }

            
            emp.setQual(qualList);
            session.persist(emp);

            System.out.println("Qualifications updated for employee " + emp.getEmpid());
        } else {
            System.out.println("Employee not found!");
        }

        tx.commit();
        session.close();
        factory.close();
        System.out.println("Program ends");
    }
}
