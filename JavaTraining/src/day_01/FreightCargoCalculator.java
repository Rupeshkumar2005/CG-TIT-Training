package day_01;

import java.util.Scanner;

public class FreightCargoCalculator {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.println("Enter the zone (N/S/E/W): ");
		char zone=kb.next().toUpperCase().charAt(0);
		System.out.println("enter the weight ");
		double weight=kb.nextDouble();
		System.out.println("Is Cargo Hazardous? (true/false): ");
		boolean hazardous=kb.nextBoolean();
		System.out.println("Is Priority Overnight? (true/false): ");
        boolean priority = kb.nextBoolean();
        double rate =0;
        switch(zone) {
        case 'N':
        	rate =12;
        	break;
        	
        case 'S':
        	rate=15;
        	break;
        case 'E':
        	rate=18;
        	break;
        case 'W':
        	rate=14;
        	break;
        default :
        	System.out.println("invalid zone");
        	return;
        }
		double baseCharge= weight*rate;
		 double heavyfee=0;
		 if(weight>50) {
			  heavyfee=baseCharge*0.10;
		 }
		 double hazardfee=0;
		 if(hazardous) {
			 hazardfee=500;
			 
		 }
		double total=baseCharge+heavyfee+hazardfee;
		if(priority) {
			total=total*1.25;
	}
		  System.out.printf("Zone Base Charge  : Rs %.2f%n", baseCharge);
	        System.out.printf("Heavy Fee (10%%)   : Rs %.2f%n", heavyfee);
	        System.out.printf("Hazard Escort Fee : Rs %.2f%n", hazardfee);
	        System.out.printf("Priority Total    : Rs %.2f%n", total);
	}	

}
