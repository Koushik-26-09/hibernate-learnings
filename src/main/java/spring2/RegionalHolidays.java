package spring2;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

//@Service
//@Component 
@Repository
public class RegionalHolidays {
	public void display() {
		System.out.println("Following are state holidays.");
	}
}
