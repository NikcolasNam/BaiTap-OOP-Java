package Lab5;

import java.time.LocalDate;

public class Student {
	private String id;
	private String firstName;
	private String lastName;
	private LocalDate birthday;
	private int cohort;
	private double GPA;
	public Student(String id, String firstName, String lastName, LocalDate birthday, int cohort, double GPA) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
		this.birthday = birthday;
		this.cohort = cohort;
		this.GPA = GPA;
	}
	public String getFirstName() {
		return firstName;
	}

	public double getGPA() {
		return GPA;
	}
	
	public String getId() {
		return id;
	}
	public String getLastName() {
		return lastName;
	}
	public LocalDate getBirthday() {
		return birthday;
	}
	public int getCohort() {
		return cohort;
	}
	@Override
	public String toString() {
		return id+" "+ firstName+" "+ lastName+" "+birthday+" "+ cohort+" "+GPA;
	}
	public int getAdmissionYear() {
		// TODO Auto-generated method stub
		return 0;
	}
	
	
}

