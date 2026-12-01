package com.office.ex.quiz;

import java.util.Scanner;

public class Q10 {

	public static void main(String[] args) {
		
		// 120이상 170미만
		
		Scanner scanner = new Scanner(System.in);
		
		 System.out.print("어린이의 신장: ");
	        float height = scanner.nextFloat();
	        
	        boolean can = (height >= 120) && (height < 170); 
	        
	        System.out.println(can);
		
		
		scanner.close();
		
	}
	
}
