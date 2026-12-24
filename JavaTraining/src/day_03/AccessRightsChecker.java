package day_03;


import java.util.Scanner;

public class AccessRightsChecker {

    public static void main(String[] args) {

        Scanner kb = new Scanner(System.in);

        System.out.print("Enter Permission Code: ");
        int code = kb.nextInt();

        if ((code & 1) != 0) {
            System.out.print("View: Yes | ");
        }
        else {
            System.out.print("View: No | ");
        }

        if ((code & 2) != 0) {
            System.out.print("Edit: Yes | ");
        }
        else {
            System.out.print("Edit: No | ");
        }

        if ((code & 4) != 0) {
            System.out.print("Delete: Yes");
        }
        else {
            System.out.print("Delete: No");
        }

        kb.close();
    }
}

