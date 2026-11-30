package com.office.ex;

public class Operator04 {

	public static void main(String[] args) {
		
		/*
		 * 논리 연산자: 피연산자의 논리 값을 이용해서 연산을 진행한다.
		 * &&(and) : 피연산자 모두 true인 경우에만 결과값이 true
		 * ||(or) : 피연산자 중 하나이상의 값이 true인 경우 결과값이 true
		 * !(not) : 현재 상태를 부정하는 연산자
		 */
		
		System.out.println((10 < 20 && 1 < 2)); // true && true => true
		System.out.println((10 < 20 && 1 > 2)); // true && false => false
		System.out.println((10 > 20 && 1 > 2)); // false && false => false
		
		System.out.println((10 < 20 || 1 < 2)); // true || true => true
		System.out.println((10 < 20 || 1 > 2)); // true || false => true 
		System.out.println((10 > 20 || 1 > 2)); // false || false => false
		// 논리 연산자들은 앞에서 이미 출력이 정해졌다면 뒷라인은 연산하지 않음
		
		boolean result = (10 < 20) && (20 < 30) && (30 > 10);
						// true && true 
						// 		true	&&	true
						//							true
		
		System.out.println("result: " + result);
		
		/*
		 * &&, || 연산자 우선순위가 다름  (&& > ||) 
		 */
		
		int num1 = 10;
		int num2 = 20;
		int num3 = 30;
		
		boolean rst = (num1 < num3) || ((num2 < num3) && (num1 > num3)); // 괄호로 묶어주는게 좋다
		//				&&에 붙어있는 피연산자부터 연산한 뒤 ||로 넘어감.
		//									
		
		System.out.println("rst: " + rst); // true
		
		/*
		 * 삼항(조건식) 연산자
		 */
		
		int passScore = 80;
		int myScore = 90;
		
		String resultForExcample = myScore >= passScore ? "SUCCESS" : "FAIL";
				// ? true인 경우 실행 : false인 경우 실행 
		
		System.out.println("resultForExcample: " + resultForExcample);
		
		// python
		/*
		 * resultForExcample = true인 경우 if 조건식 else false인 경우
		 */
		
	}
	
}
