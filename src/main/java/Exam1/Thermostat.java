package Exam1;

import java.util.Objects;

import static java.util.Objects.hash;

public class Thermostat {
    private String room;
    private double targetTemperature;
    private double minTemperature;
    private double maxTemperature;

    public Thermostat(String room, double targetTemperature, double minTemperature, double maxTemperature) {
        this.room = room;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        if(validTemperature(targetTemperature)) {
            this.targetTemperature = targetTemperature;
        }
    }

    private boolean validTemperature(double temperature) {
        return temperature <= maxTemperature && temperature >= minTemperature;
    }


    public boolean setTargetTemperatre(double temperature) {
        if(validTemperature(temperature)) {
            System.out.println("Temperature in" + room + " has been set to " + temperature);
            targetTemperature = temperature;
            return true;
        }
        System.out.println(temperature + " is out of range");
        return false;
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


    @Override
    public boolean equals(Object o) {
        if(o == null || this == o || !(o instanceof Thermostat)) {
            return super.equals(o);
        }
        Thermostat thermostat = (Thermostat) o;
        return this.room.equals(thermostat.room) && this.targetTemperature == thermostat.targetTemperature;
    }


    @Override
    public int hashCode() {
        return Objects.hash(this.minTemperature);
    }

}
