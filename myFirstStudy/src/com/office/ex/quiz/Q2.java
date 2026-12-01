package com.office.ex.quiz;

import java.util.Scanner;

public class Q2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("속도(km/h): ");
		float speed = scanner.nextFloat();
		
		System.out.print("시간(h): ");
		float time = scanner.nextFloat();
		
		float range = speed * time;
				
		System.out.println("주행 거리: " + range + "km");
		
		
		scanner.close();
		
	}
	
}
