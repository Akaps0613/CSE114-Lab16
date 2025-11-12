package Lab16;

public class TestPerson {
	public static void main(String[] args) {
		Person p = new Person("Alice", "123 Main St", "555-1111", "alice@email.com", 1998);
		Student s = new Student("Bob", "456 College Rd", "555-2222", "bob@email.com", 2002, Student.SENIOR);
		Employee e = new Employee("Charlie", "789 Office Ln", "555-3333", "charlie@email.com", 1985, 75000,
				new MyDate(2015, 8, 12));
		Faculty f = new Faculty("Dr. Kim", "890 Campus Dr", "555-4444", "kim@email.com", 1975, 90000,
				new MyDate(2010, 5, 20), "Mon/Wed 11am-12:30pm", 6);
		Staff st = new Staff("Ms. Park", "100 Admin Rd", "555-5555", "park@email.com", 1988, 65000,
				new MyDate(2018, 3, 10), "Office Manager");

		System.out.println(p);
		System.out.println(s);
		System.out.println(e);
		System.out.println(f);
		System.out.println(st);

		System.out.println("Faculty salary range: " + f.salaryRange());
		System.out.println("Person age: " + p.getAge());
	}
}
