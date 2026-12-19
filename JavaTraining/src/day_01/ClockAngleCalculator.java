package day_01;

import java.util.Scanner;

public class ClockAngleCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.print("enter the hour");
		int hour=kb.nextInt();
		System.out.print("enter the minute");
		int minute=kb.nextInt();
		if(hour<0 || hour>23 || minute<0 || minute>59) {
			System.out.println("invalid input");
			
		}else {
			double hourAngle= (hour%12)*30+minute*0.5;
			double minuteAngle=minute*6;
			double difference=Math.abs(hourAngle-minuteAngle);
			double SmallerAngle;
			if(difference>180) {
				SmallerAngle=360-difference;
			}else {
				SmallerAngle=difference;
				
			}
			System.out.println("smaller haand angle at "+ hour+ ":" +minute+" -> "+SmallerAngle);
		}
		

	}

}
