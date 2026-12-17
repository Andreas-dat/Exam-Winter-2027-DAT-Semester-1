package Exam4;

public class Truck extends Vehicle{
    private double weight;

    public Truck(String licensePlate, double weight) {
        super(licensePlate);
        this.weight = weight;
    }

    @Override
    public double calculateFees(int hours) {
        boolean newTonStarted = weight % 3500 > 0;
        int tonsStarted;
        if(newTonStarted) {
            tonsStarted = (int) weight / 3500 + 1;
        }
        else{
            tonsStarted = (int) weight/3500;
        }
        return  (50 + (10 * tonsStarted)) * hours;
    }
}
