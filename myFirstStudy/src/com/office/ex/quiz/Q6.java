package com.office.ex.quiz;

import java.util.Scanner;

public class Q6 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("국어 점수: ");
		int korean = scanner.nextInt();
		
		System.out.print("영어 점수: ");
		int english = scanner.nextInt();
		
		System.out.print("수학 점수: ");
		int math = scanner.nextInt();
		
		int total = korean + english + math;
		int average = (korean + english + math) / 3;
		
		System.out.println("총합 점수:" + total + "점");
		System.out.println("평균 점수:" + average + "점");
		
		
		
		
		scanner.close();
		
		
	}
	
}
