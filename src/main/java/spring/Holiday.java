package spring;

public class Holiday {
	private String holidayname;
	private String holidayDate;
	
	public String getHolidayname() {
		return holidayname;
	}

	public void setHolidayname(String holidayname) {
		this.holidayname = holidayname;
	}

	public String getHolidayDate() {
		return holidayDate;
	}

	public void setHolidayDate(String holidayDate) {
		this.holidayDate = holidayDate;
	}

	public Holiday() {
		super();
	}
	
	public Holiday(String holidayname, String holidayDate) {
		super();
		this.holidayname = holidayname;
		this.holidayDate = holidayDate;
	}

	public void display() {
		System.out.println(holidayname+" "+holidayDate);
	}
}
