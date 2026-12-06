package com.office.calculator;

import java.util.Scanner;

public class MainClassPx {

	public static void main(String[] args) {
		
		CalculatorPx calculator = new CalculatorPx();
		
		Scanner s = new Scanner(System.in);
		
		
		System.out.print("첫번째 숫자 입력: ");
		calculator.firstNum = s.nextInt();
		
		System.out.print("연산자 입력: ");
		calculator.operator = s.next();
		
		System.out.print("두번째 숫자 입력: ");
		calculator.secondNum = s.nextInt();
		
		calculator.execute();
		
		s.close();
		
		
	}
	
}
