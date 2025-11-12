package Lab16;

public class Employee extends Person {
	private double salary;
	private MyDate dateHired;

	public Employee(String name, String address, String phoneNumber, String emailAddress, int birthYear, double salary,
			MyDate dateHired) {
		super(name, address, phoneNumber, emailAddress, birthYear);
		this.salary = salary;
		this.dateHired = dateHired;
	}

	public double getSalary() {
		return salary;
	}

	public MyDate getDateHired() {
		return dateHired;
	}

	@Override
	public String toString() {
		return "Employee: " + super.toString();
	}

}
