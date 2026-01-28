package p1;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name="empsalary")

public class SalaryEntity {
@Id
private String salaryid;
@Column
private Date dos;
private long salary;

@ManyToOne
@JoinColumn(name="empid")
private EmployeeEntity emp;

public String getSalaryid() {
	return salaryid;
}

public void setSalaryid(String salaryid) {
	this.salaryid = salaryid;
}

public Date getDos() {
	return dos;
}

public void setDos(Date dos) {
	this.dos = dos;
}

public long getSalary() {
	return salary;
}

public void setSalary(long salary) {
	this.salary = salary;
}

public EmployeeEntity getEmp() {
	return emp;
}

public void setEmp(EmployeeEntity emp) {
	this.emp = emp;
}

public SalaryEntity(String salaryid, Date dos, long salary, EmployeeEntity emp) {

	this.salaryid = salaryid;
	this.dos = dos;
	this.salary = salary;
	this.emp = emp;
}
public SalaryEntity() {
	
}

@Override
public String toString() {
	return "salaryid=" + salaryid + ", dos=" + dos + ", salary=" + salary + ", emp=" + emp.getEmpid() ;
}
}
