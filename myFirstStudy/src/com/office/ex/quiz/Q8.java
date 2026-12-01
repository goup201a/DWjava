package com.office.ex.quiz;

import java.util.Scanner;

public class Q8 {
	
	public static void main(String[] args) {
		
	    Scanner scanner = new Scanner(System.in);
	    
	    System.out.print("길이(cm): ");
        float cm = scanner.nextFloat();
        
        float inch = cm * 0.39f;

        System.out.println(cm + "cm: " + inch + "inch");

        scanner.close();
		
	}

}
