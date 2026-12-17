package Exam1;

public class Main {

    public static void main(String[] args) {

        Thermostat livingRoom = new Thermostat("Living room", 10, 11,20);
        Thermostat bathroom = new Thermostat("Bathroom", 8,1,30);

        livingRoom.increaseTemperature();
        bathroom.setTargetTemperatre(30);

    }

}
