package spring2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan("spring2")
public class Demo21 {
	
	@Autowired
	private RegionalHolidays ob;
	public static void main(String[] args) {
		
		
		 Demo21 d= new AnnotationConfigApplicationContext(Demo21.class).getBean(Demo21.class);
	 
		d.ob.display();
		
	}	
}
