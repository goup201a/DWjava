package com.office.ex.quiz;

import java.util.Scanner;

public class Q7 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		 System.out.print("밤 최저 기온: ");
	        float minTemp = scanner.nextFloat();

	        System.out.print("낮 최고 기온: ");
	        float maxTemp = scanner.nextFloat();

	        float difference = maxTemp - minTemp;

	        System.out.println("일교차: " + difference + "도");
	        
	        scanner.close();
	        
	}
	
}
