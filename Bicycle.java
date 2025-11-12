package Lab16;

public class Bicycle extends Vehicle {
	// Constructor — bicycle always has 2 wheels
	public Bicycle(String ownerName) {
		super(ownerName, 2);
	}

	// toString
	@Override
	public String toString() {
		return "Bicycle -> " + super.toString();
	}

	// equals
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Bicycle))
			return false;
		return super.equals(obj);
	}
}
