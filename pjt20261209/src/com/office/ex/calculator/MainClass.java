package com.office.ex.calculator;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
//		Calculator calculator = new Calculator();
//		calculator.calAdd(20, 10);
//		calculator.calSub(20, 10);
//		calculator.calMul(20, 10);
//		calculator.calDiv(20, 10);
		
		Scanner s = new Scanner(System.in);
		System.out.println();
		
		boolean systemOut = true;
		
		// Calculator calculator = new Calculator();
		
		while (systemOut) { 
			
			
			Calculator calculator = new Calculator();
			
			int firstNum;
			// String operator; 이 기능은 Calculator의 operate 메서드가 하는거니까 필요없음 n1과 n2만 나눠주면 됨
			int secondNum;

			System.out.println("1. 덧셈    2. 뺄셈    3. 곱셈    4. 나눗셈    99. 종료");
			int seletedMunu = s.nextInt();
			
			switch (seletedMunu) {
			case 1:
				
				// 덧셈
				System.out.println("Input first number!");
				firstNum = s.nextInt();
				
				System.out.println("Input second number!");
				secondNum = s.nextInt();
				
				calculator.operate(firstNum, secondNum, new CalAdd());
				// new CalAdd.operate(firstNum, secondNum); -> 정상 출력됨
				// 1. new CalAdd()는 객체를 생성해서 Calculator의 ICalOperator oper에 저장
				System.out.println();
				
				break;
				
			case 2:
				
				// 뺄셈
				System.out.println("Input first number!");
				firstNum = s.nextInt();
				
				System.out.println("Input second number!");
				secondNum = s.nextInt();
				
				calculator.operate(firstNum, secondNum, new CalSub());
				System.out.println();
				
				break;
				
			case 3:
				
				// 곱셈
				System.out.println("Input first number!");
				firstNum = s.nextInt();
				
				System.out.println("Input second number!");
				secondNum = s.nextInt();
				
				calculator.operate(firstNum, secondNum, new CalMul());
				System.out.println();
				
				break;
				
			case 4:
	
				// 나눗셈
				System.out.println("Input first number!");
				firstNum = s.nextInt();
				
				System.out.println("Input second number!");
				secondNum = s.nextInt();
				
				calculator.operate(firstNum, secondNum, new CalDiv());
				System.out.println();
				
				break;
				
			case 99:
				System.out.println("프로그램 종료");
				systemOut = false;
		
				break;

			
			}
			
		}
		
	}
	
}
