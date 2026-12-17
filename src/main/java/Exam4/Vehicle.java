package Exam4;

public abstract class Vehicle {
    private String licensePlate;

    public Vehicle(String licensePlate) {
        this.licensePlate = licensePlate;
    }


    public double calculateFees(int hours) {
      return hours * 20;
    }

    public String getLicensePlate() {
        return licensePlate;
    }
}
