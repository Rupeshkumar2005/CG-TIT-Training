package day_02;

import java.util.Scanner;

public class HotelTarrif {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.println("enter the roomtype");
		char roomType=kb.next().toUpperCase().charAt(0);
		System.out.println("enter the number of nights");
		int nights=kb.nextInt();
		System.out.println("isPeakSeason ? true, false ");
		boolean isPeakSeason=kb.nextBoolean();
		System.out.println("isWeekend ? true, false ");
		boolean isWeekend=kb.nextBoolean();	
		System.out.println("includesBreakfast ? true, false ");
		boolean includesBreakfast=kb.nextBoolean();
		 double baseRate=0.0;
		 switch(roomType) {
		 case 'S':
			 baseRate=2500.0;
			 break;
		 case 'D':
			 baseRate=4000.0;
			 break;
		 case 'U':
			 baseRate=7000.0;
			 break;
		default:
			System.out.println("invalid input ");
			
		 }
		 
		  double peakUplift = isPeakSeason ? baseRate * 0.25 : 0.0;
	        double weekendFee = isWeekend ? 500.0 : 0.0;
	        double breakfastFee = includesBreakfast ? 350.0 : 0.0;
	        

	        double nightlyRate = baseRate + peakUplift + weekendFee + breakfastFee;
	        double totalBill = nightlyRate * nights;
	        System.out.printf("Nightly Rate : Rs %.2f%n", nightlyRate);
	        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalBill);
	}

}
