package com.office.ex;

public class ClassExample01 {

	public static void main(String[] args) {
		
		/*
		 * 객체 지향 프로그래밍 (OOP)
		 * 
		 * 프로그램에서 객체는 클래스로부터 생성이 된다.
		 * 
		 */
		
		// 객체 생성 연산자
		Television t1 = new Television(); 
		Television t2 = new Television(); 
		
		System.out.println("t1.color: " + t1.color); // Black
		System.out.println("t1.weight: " + t1.weight); // 
		System.out.println("t1.size: " + t1.size); 
		
		t1.switchOnOff();
		t1.upVolume();
		
		t1.color = "Red";
		System.out.println("t1.color: " + t1.color); // Red
		
		t1.energy -= 10;
		System.out.println("t1.energy: " + t1.energy);
		
		t1.energy -= 10;
		System.out.println("t1.energy: " + t1.energy);
		
	}
	
}
