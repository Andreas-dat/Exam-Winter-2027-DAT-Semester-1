package Exam4;

import java.util.ArrayList;

public class Fleet {
    private ArrayList<Vehicle> vehicles;

    public Fleet() {
        vehicles = new ArrayList<>();
    }


    public void addVehicle(Vehicle vehicle) {
        vehicles.add(vehicle);
    }

    public double totalIncome(int hours) {
        double income = 0;
        for(Vehicle v : vehicles) {
            income += v.calculateFees(hours);
        }
        return income;
    }




}
