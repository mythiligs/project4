package jdbc;

import java.sql.Date;
import java.time.LocalDate;

public class StudentDTO {
	private int sroll;
	private String first_name;
	private String lname;
	private String dob;
	private String gender;
	public StudentDTO()
	{
		super();
	}
	public StudentDTO(int sroll, String first_name, String lname, String dob, String gender) {
		super();
		this.sroll = sroll;
		this.first_name = first_name;
		this.lname = lname;
		this.dob = dob;
		this.gender = gender;
	}
	public int getSroll() {
		return sroll;
	}
	public void setSroll(int sroll) {
		this.sroll = sroll;
	}
	public String getFirst_name() {
		return first_name;
	}
	public void setFirst_name(String first_name) {
		this.first_name = first_name;
	}
	public String getLname() {
		return lname;
	}
	public void setLname(String lname) {
		this.lname = lname;
	}
	public String getDob() {
		return dob;
	}
	public void setDob(String dob) {
		this.dob = dob;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	@Override
	public String toString() {
		return "StudentDTO [sroll=" + sroll + ", first_name=" + first_name + ", lname=" + lname + ", dob=" + dob
				+ ", gender=" + gender + "]";
	}
	
}

