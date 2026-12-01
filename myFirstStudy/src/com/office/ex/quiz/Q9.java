package com.office.ex.quiz;

import java.util.Scanner;

public class Q9 {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("수입: ");
	    int income = scanner.nextInt();

	    System.out.print("지출: ");
	    int expense = scanner.nextInt();
	    
	    String revenue = (income > expense) ? "흑자" : (income < expense ? "적자" : "수지균형"); //if / else if / else
	    
	    System.out.println(revenue);
	    
	    scanner.close();
	    
	    // 좀 어려운듯
		
	}
	
}
