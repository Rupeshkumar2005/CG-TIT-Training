package day_02;

import java.util.Scanner;

public class LoanApproval {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.println("enter the score");
		int score=kb.nextInt();
		System.out.println("Enter the annual income");
		double income=kb.nextDouble();
		System.out.println("enter the debit ratio");
		double debtRatio=kb.nextDouble();
		
		if(score<600) {
			System.out.println("reject");
		}else if(score >= 750 && debtRatio <= 40.0) {
			System.out.println("Approved (Prime 9.0%)");
		}else if(score >= 600 && score <= 749 && debtRatio <= 35.0 && income >= 400000) {
			System.out.println("Approved (Standard 11.5%)");
			
		}
		 else {
			 System.out.println("Manual Review");
	        }
		
		

	}

}
