package Lab16;

public class Staff extends Employee {
	private String title;

	public Staff(String name, String address, String phoneNumber, String emailAddress, int birthYear, double salary,
			MyDate dateHired, String title) {
		super(name, address, phoneNumber, emailAddress, birthYear, salary, dateHired);
		this.title = title;
	}

	@Override
	public String toString() {
		return "Staff: " + super.toString();
	}
}
