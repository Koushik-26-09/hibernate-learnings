package spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Demo12 {
	
	public static void main(String[] args) {
		ApplicationContext ac=new ClassPathXmlApplicationContext("container.xml");
		Holiday ob=(Holiday) ac.getBean("holiday");
		
		
		ob.display();
		ob=(Holiday) ac.getBean("holiday1");
		ob.display();
		
	}
	 

}
