package Exam4;

public class Main {

    public static void main(String[] args) {

        Fleet fleet = new Fleet();

        Vehicle truck = new Truck("200",3502);
        Vehicle motorCyckle = new MotorCycle("3oo");
        Vehicle car = new Car("Hej");
        System.out.println(truck.calculateFees(1));
        System.out.println(motorCyckle.calculateFees(1));
        System.out.println(car.calculateFees(1));



        fleet.addVehicle(truck);
        fleet.addVehicle(motorCyckle);
        fleet.addVehicle(car);

        System.out.println(fleet.totalIncome(2));
    }
}
