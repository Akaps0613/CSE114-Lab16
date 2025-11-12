package Lab16;

public class Student extends Person {
	public static final String FRESHMAN = "Freshman";
	public static final String SOPHOMORE = "Sophomore";
	public static final String JUNIOR = "Junior";
	public static final String SENIOR = "Senior";

	private String status;

	public Student(String name, String address, String phoneNumber, String emailAddress, int birthYear, String status) {
		super(name, address, phoneNumber, emailAddress, birthYear);
		this.status = status;
	}

	@Override
	public String toString() {
		return "Student: " + super.toString();
	}

}
