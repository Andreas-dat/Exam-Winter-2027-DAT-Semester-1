package Exam1;

import java.util.HashMap;
import java.util.HashSet;

public class Main {

    public static void main(String[] args) {

        Thermostat livingRoom = new Thermostat("Living room", 11, 1,20);
        Thermostat bathroom = new Thermostat("Living room", 11,2,30);

        HashSet<Thermostat> set = new HashSet<>();
        HashMap<Thermostat, Integer> map = new HashMap<>();
        System.out.println(livingRoom.hashCode() == bathroom.hashCode());

        System.out.println(set.contains(livingRoom));
    }

}
