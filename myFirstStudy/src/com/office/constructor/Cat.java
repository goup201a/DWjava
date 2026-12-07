package com.office.constructor;

public class Cat {

	// 속성
	String breed;
	String color;
	
	
	// 기본 생성자
	Cat() {
		System.out.println("Cat() 생성자를 호출합니다.");
	}
	
	// 일반 생성자
	Cat(String breed) { 
		System.out.println("Cat(...) 생성자 호출합니다.");
		this.breed = breed; 
		//this.breed를 써도 되고 매겨변수명이 속성 변수와 다를 시 그대로 할당해도 됨
	}
	
	// 메서드
	public void eat() {
		System.out.println("먹이를 먹다.");
	}
	
	public void scratch() {
		System.out.println("발톱으로 할퀴다.");
	}
	
	public void meow() {
		System.out.println("야옹하고 울다");
	}
	
	
}
