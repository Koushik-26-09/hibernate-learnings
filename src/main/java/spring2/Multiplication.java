package spring2;

import org.springframework.stereotype.Component;

public class Multiplication implements Arithmetic1{

	@Override
	public double compute(double a, double b) {
		
		return a*b;
	}

}
