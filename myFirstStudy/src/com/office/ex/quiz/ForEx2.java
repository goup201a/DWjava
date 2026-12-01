package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx2 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("사용자 정수: ");
		int number = scanner.nextInt();
		
		if (number % 2 == 0) {
			System.out.println("짝수입니다~~");
		} else {
			System.out.println("홀수입니다~~");
		}
		
		scanner.close();
		
	}
	
}
