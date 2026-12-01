package com.office.ex.quiz;

import java.util.Scanner;

public class ForEx3 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("시험 점수: ");
		int myScore = scanner.nextInt();
		
		if (myScore >= 80) {
			System.out.println("축하합니다~ 합격이에요~");
		} else {
			System.out.println("허접이시네요~");
		}
		
		
	}
	
}
