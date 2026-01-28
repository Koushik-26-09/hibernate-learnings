package spring2;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;



@Configuration
@ComponentScan("spring2")
@EnableAspectJAutoProxy
public class Demo41 {
	@Autowired
	Arithmetic1 ar;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		try {
			Demo41 d=new AnnotationConfigApplicationContext(Demo41.class).getBean(Demo41.class);
			System.out.println(d.ar.compute(144,0));
		}catch(Exception e ) {
			System.out.println(e.getMessage());
		}	
	}
}



