package com.office.practice.game;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Character hero = new Character();
		
		hero.maxHP = 100;
		hero.power = 30;
		hero.count = 1;
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.print("캐릭터 행동: ");
		hero.action = scanner.next();
		
		hero.execute();
		
		
	}
	
}
