package com.office.practice.coffeeOrder;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		CoffeeOrder coffeeOrder = new CoffeeOrder();
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("아메리카노 주문 수량: ");
		coffeeOrder.americanoCount = scanner.nextInt();
		
		System.out.print("에스프레소 주문 수량: ");
		coffeeOrder.espressoCount = scanner.nextInt();
		
		coffeeOrder.order();
		
		
	}
	
}
