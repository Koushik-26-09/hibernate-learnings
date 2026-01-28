package spring;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import spring2.Addition;
import spring2.Arithmetic;
import spring2.Arithmetic1;
import spring2.Calculator;
import spring2.Division;
import spring2.Multiplication;
import spring2.Subtract;
import spring2.ValidateCalc;
@Configuration
@EnableAspectJAutoProxy
public class JavaContainer {
	@Bean
	public Arithmetic f3() {
		return new Calculator();
	}
	@Bean 
	public ValidateCalc f4() {
		return new ValidateCalc();
	}
	@Bean
	@Lazy
	@Scope(scopeName="singleton")
	public Holiday f1() {		
		Holiday ob=new Holiday();
		ob.setHolidayname("pongal");
		ob.setHolidayDate("14 Jan");	
		return ob;
	}
	@Bean 
	public Arithmetic1 f5() {
		return new Addition();
	}
	@Bean 
	public Arithmetic1 f6() {
		return new Subtract();
	}
	@Bean 
	public Arithmetic1 f7() {
		return new Multiplication();
	}
	@Bean
	public Arithmetic1 f8() {
		return new Division();		
	}
	
	@Bean
	public DriverManagerDataSource f9() {
		DriverManagerDataSource ob=new DriverManagerDataSource();
		ob.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ob.setUrl("jdbc:mysql://localhost:3306/employee");
		ob.setUsername("root");
		ob.setPassword("root@39");
		return ob;	
	}
	
	
	@Bean
	public JdbcTemplate f10(DriverManagerDataSource dataSource) {
	    return new JdbcTemplate(dataSource);
	}

	
	
}
