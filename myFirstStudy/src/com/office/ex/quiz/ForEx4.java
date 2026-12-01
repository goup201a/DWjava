package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx4 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("기계 온도: ");
		int temp = scanner.nextInt();
		
		if (temp >= 40) {
			System.out.println("Fan ON. COOLING START");
		} else {
			System.out.println("Fan OFF");
		}
		
		
	}
	
}
