package Lab16;

import java.time.LocalDate;

public class Faculty extends Employee {
	private String officeHours;
	private int rank; // 1 to 10

	public Faculty(String name, String address, String phoneNumber, String emailAddress, int birthYear, double salary,
			MyDate dateHired, String officeHours, int rank) {
		super(name, address, phoneNumber, emailAddress, birthYear, salary, dateHired);
		this.officeHours = officeHours;
		this.rank = rank;
	}

	public int salaryRange() {
		int currentYear = LocalDate.now().getYear();
		int years = currentYear - getDateHired().getYear();
		int score = rank * years;

		if (score < 10)
			return 1;
		else if (score < 20)
			return 2;
		else
			return 3;
	}

	@Override
	public String toString() {
		return "Faculty: " + super.toString();
	}

}
