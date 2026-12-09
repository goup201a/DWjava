package com.office.ex;

public class Operator03 {

	public static void main(String[] args) {
		
		/*
		 * 3. 비교 연산자: 크다 작다 같다 같지않다 연산하는 연산자
		 * 					>, >= <, <=, ==, !=
		 */
		
		int num1 = 10;
		int num2 = 20;
		
		System.out.println("num1 > num2: " + (num1 > num2)); // false
		System.out.println("num1 >= num2: " + (num1 >= num2)); // false
		System.out.println("num1 < num2: " + (num1 < num2)); // true
		System.out.println("num1 <= num2: " + (num1 <= num2)); // true
		System.out.println("num1 == num2: " + (num1 == num2)); // false 
		System.out.println("num1 != num2: " + (num1 != num2)); // true
		
		System.out.println(!!!true); // true -> false -> true -> false
		
		float num3 = 0.1f;
		double num4 = 0.1;
		System.out.println("num3 > num4: " + (num3 > num4)); // true
//		가비지 데이터 때문에 보이지 않는 소숫점이 있음
		
		System.out.println("num3 >= num4: " + (num3 >= num4)); // true
		System.out.println("num3 < num4: " + (num3 < num4)); // false
		System.out.println("num3 <= num4: " + (num3 <= num4)); // false
		System.out.println("num3 == num4: " + (num3 == num4)); // false
		System.out.println("num3 != num4: " + (num3 != num4)); // true
		
		// 문자열 비교
		String str1 = "Hello";
		String str2 = "Hello";
		System.out.println("str1 == str2: " + (str1 == str2)); // true
		
		String str4 = new String("Hello");
		String str5 = new String("Hello");
		System.out.println("str4 == str5: " + (str4 == str5)); // false (?)
		
		System.out.println("str4 == str5: " + (str4.equals(str5))); // true
		//.equals => 문자열 비교용 메서드, 메모리 이런거 다 제치고 문자열 그대로***
		
		//!=
		System.out.println("str4 != str5: " + (!str4.equals(str5))); // false
		
	}
	
}
