package Exam1;

public class Thermostat {
    private String room;
    private double targetTemperature;
    private double minTemperature;
    private double maxTemperature;

    public Thermostat(String room, double targetTemperature, double minTemperature, double maxTemperature) {
        this.room = room;
        this.targetTemperature = targetTemperature;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
    }
    public boolean setTargetTemperatre(double temperature) {
        if(temperature > maxTemperature || temperature < minTemperature) {
            System.out.println(temperature + "is outside of range");
            return false;
        }
        System.out.println("Temperature has been set to " + temperature);
        targetTemperature = temperature;
        return true;
    }

    public void increaseTemperature() {
        setTargetTemperatre(targetTemperature + 0.5);
    }

    public void decrease() {
        setTargetTemperatre(targetTemperature - 0.5);
    }

    public double getTargetTemperature() {
        return targetTemperature;
    }
}
