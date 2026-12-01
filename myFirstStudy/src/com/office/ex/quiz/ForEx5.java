package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx5 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Select Your Language");
		System.out.println("1. Korean");
		System.out.println("2. English");
		System.out.println("3. Chinese");
		
		int yourLanNum = scanner.nextInt();
		
		switch (yourLanNum) {
		case 1:
			System.out.println("Korean");
			break;
			
		case 2:
			System.out.println("English");
			break;

		case 3:
			System.out.println("Chinese");
			break;
			
		default:
			System.out.println("English");
			break;
		}
		
		scanner.close();
	}
	
}
