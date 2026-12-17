package Exam4;

public class MotorCycle extends Vehicle {

    public MotorCycle(String licensePlate) {
        super(licensePlate);
    }

    @Override
    public double calculateFees(int hours) {
        return super.calculateFees(hours) / 2;
    }
}
