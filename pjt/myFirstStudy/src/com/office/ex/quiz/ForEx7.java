package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx7 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("신장(m): ");
		float height = scanner.nextFloat();
		System.out.print("몸무게(kg): ");
		float weight = scanner.nextFloat();
		
		float BMI = weight / (height * height);
		
		if (BMI <= 18.5) {
			System.out.println("저체중");
		} else if (BMI <= 22.9) {
			System.out.println("정상");
		} else if (BMI <= 29.9) {
			System.out.println("비만 1단계");
		} else if (BMI <= 34.9) {
			System.out.println("비만 2단계");
		} else {
			System.out.println("비만 3단계");
		}
		
		
		scanner.close();
	}
	
}
