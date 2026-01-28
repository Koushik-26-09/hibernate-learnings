package p1;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;



public class Demo4 {

	public static void main(String[] args) {
		try {
					
					System.out.println("Program begins");
					Configuration cfg=new Configuration();
					cfg.configure("hibernate.cfg.xml");
					SessionFactory factory=cfg.buildSessionFactory();
					Session session = factory.openSession();
					Transaction tx = session.beginTransaction();

					
					Query<EmployeeEntity> q1 = session.createNamedQuery(
					    "EmployeeEntity.findByFirstName", EmployeeEntity.class);
					q1.setParameter("name", "zoro");
					List<EmployeeEntity> list1 = q1.getResultList();
					list1.forEach(System.out::println);

					

					tx.commit();
					session.close();

					System.out.println("Program ends");
					
		
				} catch (Exception e) {
					System.out.println(e.getMessage());
					
				}
			}
	public static void f1(Object  ee[]) {
		System.out.println(ee[0]+" "+ee[1]);
	}
}
