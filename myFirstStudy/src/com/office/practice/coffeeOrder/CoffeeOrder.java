package com.office.practice.coffeeOrder;

public class CoffeeOrder {

	// 속성
	
	int americano = 5500; // 아메리카노 가격
	int espresso = 4500; // 에스프레소 가격
	int americanoCount = 0; // 주문할 커피 개수
	int espressoCount = 0;
	int total = 0; // 총 금액
	
	
	// 메서드
	
	public void americanoPrice() {
		int price1 = (americano * americanoCount);
		System.out.println("아메리카노 총 가격: " + price1 + "원");
	}
	
	public void espressoPrice() {
		int price2 = (espresso * espressoCount);
		System.out.println("에스프레소 총 가격: " + price2 + "원");
	}

	public void totalPrice() {
		total = (americano * americanoCount) + (espresso * espressoCount);
		System.out.println("내야 할 금액: " + total + "원");
	}
	
	public void order() {
		americanoPrice();
		espressoPrice();
		totalPrice();
		
	}
	
	
}
