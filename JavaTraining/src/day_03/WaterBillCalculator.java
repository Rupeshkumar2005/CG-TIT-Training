package day_03;


import java.util.Scanner;

public class WaterBillCalculator {

    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.print("Enter Water Usage in kL: ");
        double usage = kb.nextDouble();

        double charge = 0;
        double levy = 0;
        double rebate = 0;
        double total;

        // Progressive slab calculation

        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) +
                     ((usage - 20) * 28);
        }
        else {
            charge = (20 * 15) +
                     (30 * 28) +
                     ((usage - 50) * 42);
        }

        // Rebate and levy calculation

        if (usage < 15) {
            rebate = 100;
        }
        else if (usage > 60) {
            levy = charge * 12 / 100;
        }

        total = charge + levy - rebate;

        System.out.printf("Usage Charge: Rs %.2f%n", charge);
        System.out.printf("Rebate: Rs %.2f%n", rebate);
        System.out.printf("Levy (12%%): Rs %.2f%n", levy);
        System.out.printf("Total Bill: Rs %.2f%n", total);

        kb.close();
    }
}

