package day_02;

import java.util.Scanner;

public class WarehouseZoneOverlapChecker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner kb = new Scanner(System.in);
		 int x1 = kb.nextInt();
	        int y1 = kb.nextInt();
	        int x2 = kb.nextInt();
	        int y2 = kb.nextInt();
	        int x3 = kb.nextInt();
	        int y3 = kb.nextInt();
	        int x4 = kb.nextInt();
	        int y4 = kb.nextInt();
	        int overlapWidth = Math.min(x2, x4) - Math.max(x1, x3);
	        int overlapHeight = Math.min(y2, y4) - Math.max(y1, y3);
	        if (overlapWidth > 0 && overlapHeight > 0) {
	            int overlapArea = overlapWidth * overlapHeight;
	            System.out.println("Zones Overlap: Yes | Overlap Area: " + overlapArea + " sq.m");
	        } else {
	            System.out.println("Zones Overlap: No | Overlap Area: 0 sq.m");
	        }
	}

}
