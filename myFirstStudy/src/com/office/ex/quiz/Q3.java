package com.office.ex.quiz;

import java.util.Scanner;

public class Q3 {

	public static void main(String[] args) {
		
		//필요한 것
		/*
		 * 하루 업무량이 3대 * 8시간 = 24임 즉 하루 업무량이 24.
		 * 근무시간이 5시간이 되면 3대 * 5시간 = 15임, 즉 9가 모자름.
		 * 그럼? 2대를 더 불러와서 5대 * 5시간으로 = 25임.
		 * 근데 이걸 어떻게 하지
		 * 우선 근무시간 입력 칸이 필요
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("근무시간: "); 
		int time = scanner.nextInt();
		
		int computer = 24 / time; //필요 컴퓨터 수
		computer = (24 % time > 0) ? computer +1 : computer; // (나머지 이용)
		
//		computer = time * computer == 24 ? computer : computer +1; (24보다 총량이 클 때)
		
		System.out.println("필요한 컴퓨터 수: " + computer + "대");
		
		
		scanner.close();	
				
	}
	
}
