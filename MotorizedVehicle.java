package Lab16;

public class MotorizedVehicle extends Vehicle {
	private double engineVolume; // in liters

	// Constructor
	public MotorizedVehicle(String ownerName, int wheelNum, double engineVolume) {
		super(ownerName, wheelNum);
		this.engineVolume = engineVolume;
	}

	// Getter and Setter
	public double getEngineVolume() {
		return engineVolume;
	}

	public void setEngineVolume(double engineVolume) {
		this.engineVolume = engineVolume;
	}

	// Method to compute horsepower measure
	public double computeHorsepower() {
		return getWheelNum() * engineVolume;
	}

	// toString
	@Override
	public String toString() {
		return "MotorizedVehicle -> " + super.toString() + ", Engine Volume: " + engineVolume + "L";
	}

	// equals
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof MotorizedVehicle))
			return false;
		MotorizedVehicle other = (MotorizedVehicle) obj;
		return super.equals(other) && Double.compare(engineVolume, other.engineVolume) == 0;
	}

}
