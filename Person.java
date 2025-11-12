package Lab16;

import java.time.LocalDate;

public class Person {
	private String name;
	private String address;
	private String phoneNumber;
	private String emailAddress;
	private int birthYear; // to calculate age

	public Person(String name, String address, String phoneNumber, String emailAddress, int birthYear) {
		this.name = name;
		this.address = address;
		this.phoneNumber = phoneNumber;
		this.emailAddress = emailAddress;
		this.birthYear = birthYear;
	}

	public int getAge() {
		int currentYear = LocalDate.now().getYear();
        return currentYear - birthYear;
	}

	@Override
	public String toString() {
		return "Person: " + name;
	}

}
