package day_03;

import java.util.Scanner;

public class ThermostatModeSelector {
	public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.print("Enter Season (S/W): ");
        char season = kb.next().charAt(0);

        System.out.print("Enter Room Temperature: ");
        int temperature = kb.nextInt();

        String mode = "";

        if (season == 'S') {

            if (temperature > 28) {
                mode = "High Cool";
            }
            else if (temperature >= 23) {
                mode = "Eco Cool";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Summer");

        }
        else if (season == 'W') {

            if (temperature < 16) {
                mode = "High Heat";
            }
            else if (temperature <= 22) {
                mode = "Eco Heat";
            }
            else {
                mode = "Fan Only";
            }

            System.out.println("Season: Winter");

        }
        else {
            System.out.println("Invalid Season");
            kb.close();
            return;
        }

        System.out.println("Temp: " + temperature +
                           " C -> Mode: " + mode);

        kb.close();
    }

}
