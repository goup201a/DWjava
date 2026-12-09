package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx1 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("현재 속도(km/h): ");
		int speed = scanner.nextInt();
		
		if (speed > 50) {
			System.out.println("경고! 경고! 멈추세요!");
		}
		else {
			System.out.println("정상이십니다~");
		}
		
		scanner.close();
	}
	
}
