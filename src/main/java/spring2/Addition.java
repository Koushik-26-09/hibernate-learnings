package spring2;

import org.springframework.stereotype.Component;

@Component
public class Addition  implements Arithmetic1 {

	@Override
	public double compute(double a, double b) {
		// TODO Auto-generated method stub
		return a+b;
	}

}
