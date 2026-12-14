package com.office.ex.memberMemo;

public class MainClass {

	public static void main(String[] args) { // 프로그램 시작
		
		// 회원·메모 메뉴 담당 객체 생성
		MemberController memberController = new MemberController();
		 
		// 메뉴 실행 시작
	    memberController.execute();

	}
	
}
