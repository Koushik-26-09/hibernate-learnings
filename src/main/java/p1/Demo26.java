package p1;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Demo26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Program starts");
        Configuration conf = new Configuration();
        conf.configure("hibernate.cfg.xml");
        SessionFactory factory = conf.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        
        List<EmployeeEntity> employees=(List<EmployeeEntity>) session.createNamedQuery("EmployeeEntity.findAllWithQualOuter").list();
        employees.forEach((e)->{
        	StringBuilder sb=new StringBuilder();
        	for(QualificationEntity x:e.getQual()) {
        		sb.append(x.getQname()+" ");
        		
        		
        	}
        	System.out.println(e.getEmpid()+" "+e.getEmpfname()+" "+sb.toString());
        });
        tx.commit();
        session.close();
	}

}
