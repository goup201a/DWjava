package com.office.calculator;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		Calculator calculator = new Calculator(); // 계산기 클래스를 불러와서 새 객체 생성 -> 이제 만들어놓은 속성과 기능을 쓸 수 있음
		
		
		System.out.print("첫 번째 숫자 입력: ");
		calculator.firstNum = scanner.nextInt();		
		
		System.out.print("연산자(+, -, *, /) 입력: ");
		calculator.operator = scanner.next();
		
		System.out.println("두 번째 숫자 입력: ");
		calculator.secondNum = scanner.nextInt();
		
		calculator.execute();
		
		scanner.close();
		
	}
	
}
