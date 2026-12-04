package com.office.practice.calculator;

public class CalculatorClass {
	
	//속성 - 숫자입력, 연산자, 숫자입력 -> 값
	int firstNum = 0; // 첫번째 숫자
	String operator = ""; // 아직 값을 넣지 않았다는 뜻
	int secondNum = 0; // 두번째 숫자
	int result = 0; // 결과
	
	
	//기능 - 더하기 빼기 등등의 연산자와, 결과값 출력을 위한 것
	public void add() { // 더하기
		result = firstNum + secondNum;
		System.out.println(result);
	}
	
	public void min() { // 빼기
		result = firstNum - secondNum;
		System.out.println(result);
	}
	
	public void mul() { // 곱하기
		result = firstNum * secondNum;
		System.out.println(result);
	}
	
	public void div() { // 나누기
		result = firstNum / secondNum;
		System.out.println(result);
	}
	
	public void calculation() {
		
		switch (operator) {
		case "+":
			add();
			break;

		case "-":
			min();
			break;
			
		case "*":
			mul();
			break;
			
		case "/":
			div();
			break;
		}
	}
	
	
	
}
