package spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Demo2 {

	public static void main(String[] args) {
		ApplicationContext ac=new AnnotationConfigApplicationContext(JavaContainer.class);
		Holiday ob=(Holiday) ac.getBean("f2");
		ob.display();

	}
}
