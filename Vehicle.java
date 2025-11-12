package Lab16;

public class Vehicle {
	private String ownerName;
	private int wheelNum;

	public Vehicle(String ownerName, int wheelNum) {
		this.ownerName = ownerName;
		this.wheelNum = wheelNum;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public int getWheelNum() {
		return wheelNum;
	}

	public void setWheelNum(int wheelNum) {
		this.wheelNum = wheelNum;
	}

	@Override
	public String toString() {
		return "Owner: " + ownerName + ", Wheels: " + wheelNum;
	}

	public boolean equals(Object obj) {
		if (this == obj)
			return true; // same reference
		if (obj == null || getClass() != obj.getClass())
			return false;
		Vehicle other = (Vehicle) obj;
		return wheelNum == other.wheelNum && ownerName.equals(other.ownerName);
	}

	// Test main method
	public static void main(String[] args) {
		Bicycle b1 = new Bicycle("Alice");
		MotorizedVehicle m1 = new MotorizedVehicle("Bob", 4, 2.0);

		System.out.println("Testing Bicycle:");
		System.out.println(b1);
		System.out.println();

		System.out.println("Testing Motorized Vehicle:");
		System.out.println(m1);
		System.out.println("Horsepower measure: " + m1.computeHorsepower());
		System.out.println();

		// Equality test
		MotorizedVehicle m2 = new MotorizedVehicle("Bob", 4, 2.0);
		System.out.println("m1 equals m2? " + m1.equals(m2));
	}
}
