package spring2;

import org.springframework.stereotype.Component;

@Component
public class Calculator  implements Arithmetic {

	@Override
	public Double add(double a, double b) {
		
		return a+b;
	}

	@Override
	public Double sub(double a, double b) {
		// TODO Auto-generated method stub
		return a-b;
	}

	@Override
	public Double mul(double a, double b) {
		// TODO Auto-generated method stub
		return a*b;
	}

	@Override
	public Double div(double a, double b) {
		// TODO Auto-generated method stub
		return a/b;
	}
	
}
