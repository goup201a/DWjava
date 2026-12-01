package com.office.ex.quiz;

import java.util.Scanner;

public class Q4 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("가로 길이: ");
		float width = scanner.nextFloat();
		
		System.out.print("세로 길이: ");
		float length = scanner.nextFloat();
		
		float quadrangle = width * length;
		float triangle = (width * length) / 2;
		
		System.out.println("사각형 크기: " + quadrangle);
		System.out.println("삼각형 크기: " + triangle);
		
		
		scanner.close();
		
	}
	
}
