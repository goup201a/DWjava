package com.office.ex;

import java.util.Scanner;

public class Operator01 {

	public static void main(String[] args) {
		
		/*
		 * java연산자 종류
		 * 산술 연산자: +, -, *, /, %, ++, --
		 * 할당 연산자: =, +=, -=, *=, /=, %=
		 * 비교 연산자: ==, !=, >, <, >=, <= ==> 결과값은 boolean으로 출력
		 * 논리 연산자: &&, ||, !
		 * 삼항 연산자: (조건식 연산자) 조건식 ? true면 실행 : false면 실행
		 */
		
		/*
		 * 1. 산술 연산자
		 * 1-1. 덧셈 연산자(+)
		 */
		int n1 = 10;
		int n2 = 20;
		System.out.println("n1 + n2 = " + (n1 + n2)); //30 현재 Str과 int를 연결했으니 저 사이의 +는 연결연산자다
		
		// 1-2. 뺄셈 연산자(-)
		System.out.println("n1 - n2 = " + (n1 - n2)); //-10 
		
		// 1-3. 곱셈 연산자(*)
		System.out.println("n1 * n2 = " + (n1 * n2)); // 200
		
		// 1-4. 나눗셈 연산자(/)
		System.out.println("n1 / n2 = " + ((double)n1 / n2)); 
		// 0  -> 0.5가 나와야 하지만 정수형 자료형이기 때문에 실수로 바꿔주기 둘 중 하나만
		
		System.out.println("0 / 10 = " + (0 / 10)); // 0은 어떤걸 나눠도 0이 나옴
//		System.out.println("10 / 0 = " + (10 / 0)); // 0은 어떤 수와도 나눠질 수 없음

//		Scanner scanner = new Scanner(System.in);
		
//		System.out.println("나눗셈을 하기 위한 정수 2개 입력하세요.");
//		int inputNumber1 = scanner.nextInt();
//		int inputNumber2 = scanner.nextInt();
		
//		System.out.println(inputNumber1 / inputNumber2);
		
//		scanner.close();
		
		// 1-5. 나머지 연산자 (%)
		System.out.println("n1 % n2 = " + (n1 % n2)); // 10 % 20 ==> 10
		
		
	}
	
}
