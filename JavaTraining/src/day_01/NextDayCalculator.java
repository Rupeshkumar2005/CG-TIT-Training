package day_01;

import java.util.Scanner;

public class NextDayCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner kb=new Scanner(System.in);
		System.out.print("enter date (DD-MM-YYYY): ");
		String date =kb.nextLine();
		String []parts =date.split("-");
		int day=Integer.parseInt(parts[0]);
		int month=Integer.parseInt(parts[1]);
		int year=Integer.parseInt(parts[2]);
		boolean leapYear=false;
		if(year%400==0||(year%4==0 &&year%100!=0)) {
			leapYear=true;
		}
		int daysInMonth=0;
		if(month==1||month==3||month==5||month==7||month==8||month==10||month==12) {
			daysInMonth=31;
			
		} else if (month == 4 || month == 6 ||
                month == 9 || month == 11) {

         daysInMonth = 30;

     }else if (month == 2) {

         if (leapYear) {
             daysInMonth = 29;
         } else {
             daysInMonth = 28;
         }
     }else {
    	 System.out.println("invalid month");
    	 return;
     }
		if(day<1|| day>daysInMonth) {
			System.out.println("invalid daate");
		}else if(day<daysInMonth) {
			day++;
		}else {
			day=1;
			if(month==12) {
				month=1;
				year++;
			}else{
				month++;
			}
		}
		System.out.printf("Next Date: %s-%s-%s%n",day,month,year);
		

	}

}
