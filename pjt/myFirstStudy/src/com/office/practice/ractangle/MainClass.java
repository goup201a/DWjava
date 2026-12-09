package com.office.practice.ractangle;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Rectangle rectangle = new Rectangle(); 
		// 생성한 클래스 불러오기해서 rectangle 변수 안에 저장, 이제 쓸 수 있음
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("가로 길이 입력: ");
		rectangle.width = scanner.nextInt();
		
		System.out.print("세로 길이 입력: ");
		rectangle.height = scanner.nextInt();
		
		rectangle.input();
		
		
	}
	
}
