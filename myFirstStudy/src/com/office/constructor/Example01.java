package com.office.constructor;

public class Example01 {

	public static void main(String[] args) {
		
		Cat cat1 = new Cat(); // 새 객체와 생성자 만들기
		cat1.breed = "페르시안";
		System.out.println("첫 번째 고양이 품종: " + cat1.breed);
		
		Cat cat2 = new Cat(); // 새 객체와 생성자 만들기
		cat2.breed = "샴";
		System.out.println("두 번째 고양이 품종: " + cat2.breed);
				
		Cat cat3 = new Cat(); // 새 객체와 생성자 만들기
		cat3.breed = "렉돌";
		System.out.println("세 번째 고양이 품종: " + cat3.breed);
		
		
		Cat cat4 = new Cat("러시안블루");
		System.out.println("네 번째 고양이 품종: " + cat4.breed);
		
	}
	
}
