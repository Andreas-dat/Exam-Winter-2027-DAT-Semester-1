package Exam5;

import java.util.Scanner;

public class TextUI {
    private static Scanner scanner = new Scanner(System.in);
    public static String promptText(String msg) {
        dissplaymesage(msg);
        String prompt = scanner.nextLine();
        return prompt;
    }

    public static void dissplaymesage(String msg) {
        System.out.println(msg);
    }

    public static boolean promptBinary(String msg) {

        String prompt = promptText(msg);
        if(prompt.equalsIgnoreCase("y")) {
            return true;
        }
        else if(prompt.equalsIgnoreCase("n")) {
            return false;
        }
       return promptBinary("Wrong input try again\n" + msg);


    }


}
