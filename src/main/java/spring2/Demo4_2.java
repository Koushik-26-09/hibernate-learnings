package spring2;

import java.util.List;
import java.util.Map;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import spring.JavaContainer;

public class Demo4_2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			ApplicationContext ac=new AnnotationConfigApplicationContext(JavaContainer.class);
			
			//DriverManagerDataSource dr=(DriverManagerDataSource) ac.getBean("f9");
			JdbcTemplate jt = ac.getBean(JdbcTemplate.class);
			
			
			String query1="insert into empmaster values(?,?,?,?)";
			int output=jt.update(query1,"E017","1998-03-03","Sabo","Marine");
			System.out.println(output);
				
			
			String query2="Select * from empmaster";
			List<Map<String,Object>> l1=jt.queryForList(query2);
			l1.forEach((l2)->{
				System.out.println(l2.get("empid")+" "+l2.get("empfname")+" "+l2.get("emplname")+" "+l2.get("empdob"));
				
			});
		} catch (Exception e) {
			System.out.println(e.getMessage());
			// TODO: handle exception
		}
	
	}

}
