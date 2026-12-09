package com.office.ex.quiz;

import java.util.Scanner;

public class ex {

	public static void main(String[] args) {
		int num = 70;
		if (num < 700) {
			System.out.println("100보다 숫자가 작음");
		} else if (num > 50) {
			System.out.println("숫자가 50보다 큽니다");
		}
		
		
		Scanner s = new Scanner(System.in);
		int x = s.nextInt();
		int y = s.nextInt();
		int z = s.nextInt();
		
		if (x > y) {
			if (x > z) {
				System.out.println(x + "는 가장 큰 정수입니다");
			} else {
				System.out.println(x + " 는 가장 큰 정수가 아닙니다");
			}
		}
		else {
			System.out.println(x + "은(/는) 가장 큰 정수가 아닙니다");
		}
		
	}
	
}
