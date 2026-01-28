package spring2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import spring.JavaContainer;

public class Demo2 {

	public static void main(String[] args) {
		
		try {
			ApplicationContext ac=new AnnotationConfigApplicationContext(JavaContainer.class);
			Arithmetic ar=(Arithmetic) ac.getBean("f3");
			System.out.println(ar.div(19999,2));
			System.out.println(ar.div(19999,-0));
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println("Error: "+e.getMessage());
		}
	}
}
