package com.office.ex;

public class Condition_if {

	public static void main(String[] args) {
		
		/*
		 * 제어문 -> 조건문 -> if문
		 * if문: ~라면 => 특정 조건에 만족한다면 특정 실행문을 실행해라
		 */
		
		/*
		if  (조건식) {
			조건식의 결과가 참인 경우 실행하는 실행문
		}
		*/
		
		// 나의 시험 성적이 80이상이면 상을 받는다.
		int myScore = 75;
		if (myScore >= 80) {
			System.out.println("상을 받는다.");
		}
		
		
		// 로그인: ID와 PW가 일치하면 로그인 성공!
		
		String myId = "gildong";
		String myPw = "1234";
		
//		if (myId.equals("gildong") && myPw.equals("1234")) {
//			System.out.println("LOGIN SUCCESS!!");
//		}
		
		
		// 로그인: ID와 PW가 일치하면 로그인 성공!을 출력하고,
		// 				그렇지 않으면 로그인 실패를 출력
		
		
//		if (myId.equals("gildong") && myPw.equals("1234")) {
//			System.out.println("LOGIN SUCCESS!!");
//		}
		
//		if (!myId.equals("gildong") || !myPw.equals("1234")) {
//			System.out.println("LOGIN FAIL!!");
//		} 
		
		
		if (myId.equals("gildong") && myPw.equals("1234")) {
			System.out.println("LOGIN SUCCESS!!");
		} else {
			System.out.println("LOGIN FAIL!!");
		}
			
		
		// 나의 시험성적이 80 이상이면 엄마가 장난감을 사주시고, 
		// 80 미만이면 회초리를 드신다.
		myScore = 79;
		if (myScore >= 80) {
			System.out.println("장난감 획득!");
		} else {
			System.out.println("회초리 빠악!");
		}
		
		
		/*
		 * if ~ else if문: 다중 비교
		 */
		/*
		 * 시험 성적이 90이상이면 'A'학점
		 * 			80이상 90미만이면 'B'
		 * 			70이상 80미만이면 'C'
		 * 			60이상 70미만이면 'D'
		 * 			60미만이면 'F'
		 */
		
		int score = 50;
		
		if (score >= 90) {
			System.out.println("학점: " + "A");
		} else if (score >= 80 && score < 90) {
			System.out.println("학점: " + "B");
		} else if (score >= 70 && score < 80) {
			System.out.println("학점: " + "C");
		} else if (score >= 60 && score < 70) {
			System.out.println("학점: " + "D");
		} else {
			System.out.println("학점: " + "F");
		}
		
		
	}
	
}
