package com.office.ex;

import javax.swing.plaf.synth.SynthOptionPaneUI;

public class Operator02 {

	public static void main(String[] args) {
		
		/*
		 * 2. 할당 연산자(대입 연산자)
		 *		할당 연산자: =
		 *		복합대입 연산자: +=, -=, *=, /=, %=
		 *		자동증감 연산자: ++, --
		 */
		
		int number = 10;
		
		// += : + =
		number = number + 100; // number = 10 + 100 ==> 110
		number += 100; 
		number -= 100; 
		number *= 100; 
		number /= 100; 
		number %= 100;
		
		int num = 1;
		System.out.println("num: " + num);
		
//		num = num +1;
//	s	num += 1;
		num++;
		System.out.println("num: " + num); 
		
		num--;
		System.out.println("num: " + num); 
		
		// 자동증감 연산자에는 전위, 후위 연산자가 있다. 구분해서 사용해야 함
		int data = 10;
		System.out.println("data: " + data);
		
		int result = 0;
		System.out.println("result: " + result);
		
		/*
		result = data++;
		System.out.println("result: " + result); // 10
		System.out.println("data: " + data); // 11
		// 할당 연산자가 자동증감 연산자보다 우선임. (후위 연산자)
		*/
		
		result = ++data;
		System.out.println("result: " + result); // 11
		System.out.println("data: " + data); // 11
		// 먼저 1을 올리고 들어간다 (전위 연산자)
		
	}
	
}
