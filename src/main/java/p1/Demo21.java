package p1;

import java.text.SimpleDateFormat;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo21 {

	public static void main(String[] args) {
		try {
			System.out.println("Program starts");
			Configuration conf=new Configuration();
			conf.configure("hibernate.cfg.xml");
			SessionFactory factory=conf.buildSessionFactory();
			Session session=factory.openSession();
			
			Transaction ts=session.beginTransaction();
			SimpleDateFormat date1=new SimpleDateFormat("yyyy-MM-dd");
			
			String ch="1";
			EmployeeEntity ee=new EmployeeEntity();
			
			do {
				System.out.println("Enter the Employe Id:");
				ee.setEmpid(Read.sc.nextLine());
				
				System.out.println("Enter Salary Id, Date of salary ,Salary:");
				SalaryEntity se=new SalaryEntity(Read.sc.nextLine(),date1.parse(Read.sc.nextLine()),Integer.parseInt(Read.sc.nextLine()),ee);

				
				System.out.println("Enter 0 to exit:");
				ch=Read.sc.next();
				session.persist(se);
			} while (ch.equals("1"));
			ts.commit();
			session.close();
			System.out.println("Program ends");
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}

	}

}
