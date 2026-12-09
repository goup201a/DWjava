package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx6 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("당신의 가구 인원 수: ");
		int yourFamily = scanner.nextInt();
		
		if (yourFamily <= 1 && yourFamily > 0) {
			System.out.println("국가재난지원금: " + "400,000원");
		} else if (yourFamily <= 2 && yourFamily > 1) {
			System.out.println("국가재난지원금: " + "600,000원");
		} else if (yourFamily <= 3 && yourFamily > 2) {
			System.out.println("국가재난지원금: " + "800,000원");
		} else if (yourFamily > 3) {
			System.out.println("국가재난지원금: " + "1,000,000원");
		} 
		
		
		scanner.close();
		
	}
	
}
