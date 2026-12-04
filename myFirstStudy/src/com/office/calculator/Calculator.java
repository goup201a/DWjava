package com.office.calculator;

public class Calculator { // 클래스 계산기 생성

		// 속성
		int firstNum = 0; // 첫 숫자
		String operator = ""; // 연산자 
		int secondNum = 0; // 두 번째 숫자
		int result = 0; // 결과 초기화
		
		// 기능
		public void addFunction() {  //
			result = firstNum + secondNum;
			System.out.println(result);
		}
			
		public void subFunction() {
			result = firstNum - secondNum;
			System.out.println(result);
		}	
		
		public void mulFunction() {
			result = firstNum * secondNum;
			System.out.println(result);
		}
			
		public void divFunction() {
			result = firstNum / secondNum;
			System.out.println(result);
		}
			
		public void execute() {
			
			switch (operator) {
			case "+":
				addFunction();
				break;
				
			case "-":
				subFunction();
				break;
			
			case "*":
				mulFunction();
				break;
				
			case "/":
				divFunction();
				break;
			}
		}
		
}
