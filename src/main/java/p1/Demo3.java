package p1;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;



public class Demo3 {

	public static void main(String[] args) {
		try {
					
					System.out.println("Program begins");
					Configuration cfg=new Configuration();
					cfg.configure("hibernate.cfg.xml");
					SessionFactory factory=cfg.buildSessionFactory();
					Session session=factory.openSession();
					
					Transaction transaction=session.beginTransaction();
					
					
					
					List<Object[]> list=session.createQuery( "select e.empid ,e.empfname from EmployeeEntity e", Object[].class).list();
					list.forEach(Demo3::f1);
					
					transaction.commit();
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
