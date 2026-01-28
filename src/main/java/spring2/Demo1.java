package spring2;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import spring.JavaContainer;

public class Demo1 {

	public static void main(String[] args) {
		try {
			@SuppressWarnings("resource")
			ApplicationContext ac=new AnnotationConfigApplicationContext(JavaContainer.class);
			Arithmetic1 ar=(Arithmetic1) ac.getBean("f6");
			System.out.println(ar.compute(19999,53));
		} catch (Exception e) {
			
			System.out.println("Error: "+e.getMessage());
		}

	}

}
