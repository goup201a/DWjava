package com.office.ex.quiz;

import java.util.Scanner;

public class Q1 {

	public static void main(String[] args) {
		
		//필요한 것
		/*
		 * 수심 입력 칸
		 * 어떤 식을 넣어야되나 기본 수온 20도, 현재 수심에서? 10m * 0.7도를 현재 수심으로 곱해주면? 되겠지 뭐
		 */
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("수심: ");
		float deep = scanner.nextFloat();
		
		float temp = 20 - (deep / 10 * 0.7f);
		// 원래 수온 - 현재 수심 / 10m 내려갈 때마다 0.7도씩 낮아짐
		
		System.out.println("수온: " + temp + "도");
		
		
		scanner.close();
		
	}
	
}
