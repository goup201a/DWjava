package com.office.ex.quiz;

import java.util.Scanner;

public class Q5 {

	public static void main(String[] args) {
		
//		다 합하면 1시간은 3600초, 1분은 60초. 둘이 곱해서 더하기
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("시간(h): ");
		int hour = scanner.nextInt();
		
		System.out.print("분(m): ");
		int minute = scanner.nextInt();
		
		System.out.print("초(s): ");
		int second = scanner.nextInt();
		
		
		int secondTime = (hour * 3600) + (minute * 60) + second;
		
		System.out.println("시간: " + secondTime + "초");
		
		
		scanner.close();
		
	}
	
}
