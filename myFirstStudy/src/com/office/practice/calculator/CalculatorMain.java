package com.office.practice.calculator;

import java.util.Scanner;

public class CalculatorMain {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		CalculatorClass calculator = new CalculatorClass(); //같은 패키지 내의 클래스 중에서 가져옴
		
		System.out.print("첫 번째 숫자 입력: ");
		calculator.firstNum = scanner.nextInt();
		
		System.out.print("연산자 입력: ");
		calculator.operator = scanner.next();
		
		System.out.print("두 번째 숫자 입력: ");
		calculator.secondNum = scanner.nextInt();
		
		calculator.calculation();
		
	}
	
}
