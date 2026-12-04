package com.office.practice.game;

public class Character {

	//속성
	
	String action = "";
	int maxHP = 0; // 최대 체력
	int power = 0; // 공격 데미지
	int count = 0; // 몇번 공격했나
	int heal = maxHP / 2;; // 힐: 전체체력의 50퍼
	int defence = power / 2;; // 방어: 공격의 절반만 받음
	
	//메서드
	
	public void attack() {
		System.out.println("캐릭터가 공격하였다!" + power + "만큼 데미지를 주었다!");
	}
	
	public void defence() {
		System.out.println("캐릭터가 방어하였다!" + defence + "만큼 데미지를 받았다!");
	}
	
	public void heal() {
		System.out.println("캐릭터가 회복하였다!" + heal + "만큼 회복하였다!");
	}
	
	public void execute() { //플레이어가 셋 중 하나를 입력하면 메서드가 발동
		switch (action) {
		case "공격":
			attack();
			break;
		
		case "방어":
			defence();
			break;
			
		case "회복":
			heal();
			break;
		}
	}
	
}
