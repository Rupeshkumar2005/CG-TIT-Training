package day_01;

import java.util.Scanner;

public class AnnualPersonalIncomeTaxCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.println("enter the amount");
		double salary=  kb.nextDouble();
		double Basetax=0.0;
		if(salary>1200000) {
			Basetax=(400000*0.05)+(500000*0.10)+((salary-1200000)*0.15);
		}else if(salary>700000) {
			Basetax=(400000*0.5)+((salary-700000)*.10);
			
		}else if(salary>300000) {
			Basetax=(salary-300000)*0.5;
		}
		 double cess = Basetax * 0.04;
		 double totalTax = Basetax + cess;
		 double netTakeHome = salary - totalTax;
		 
			
		 System.out.println("netTakeHome = "+netTakeHome);
		

	}

}
