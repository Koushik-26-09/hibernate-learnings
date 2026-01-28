package spring2;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.After;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Order(1)
@Component 
public class ValidateCalc {
	

	@Before("execution(* *.*(double, double))")
	public void checkZero(JoinPoint jp) throws IllegalArgumentException{
			if((Double) jp.getArgs()[1]==0) {
				throw new IllegalArgumentException("Second Argument cannot be zero.");
		}
	}
	
	@Before("execution(* *.*(double, double))")
	public void checkNegative(JoinPoint jp) throws IllegalArgumentException{
		for(Object ob:jp.getArgs()) {
			if((Double) (ob)<0) {
				throw new IllegalArgumentException("Negative number not allowed");
			}
		}
	}
	

	@AfterReturning(pointcut="execution(* *.*(double, double))",returning="result")
	public void checkReturn(JoinPoint jp1,Object result) throws IllegalArgumentException{
		
		if((Double) result >200000) {
			throw new IllegalArgumentException("Unable to transact the process");
		}
	}
}
