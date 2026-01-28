package p1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo25 {
    public static void main(String[] args) {
        System.out.println("Program starts");
        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");
        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        List<QualificationEntity> qualList = new ArrayList<>();
        qualList.add(new QualificationEntity("q004",null));
        
        qualList.add(new QualificationEntity("q005",null));
        
        EmployeeEntity emp=new EmployeeEntity("E020","koushik","s",null,qualList);
        session.persist(emp);
       
        tx.commit();
        session.close();
        factory.close();
        System.out.println("Program ends");
    }
}
