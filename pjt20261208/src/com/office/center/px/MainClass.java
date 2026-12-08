package com.office.center.px;

import java.util.Scanner;

public class MainClass {
	
	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CenterDB centerDB = new CenterDB(); // 멤버 값을 저장하기 위한 객체
		
		while(systemFlag) { 
			
			System.out.println("1. 회원 등록    2. 회원조회    99. 시스템 종료");
			int seletedMenu = scanner.nextInt();
			
			String memId; // 회원조회 창에서 쓰기 때문에 case 밖에서 선언
			String memPw;
			
			switch (seletedMenu) {
			case 1:
				//회원 등록
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
				
				System.out.println("Input new member MAIL!!");
				String memMail = scanner.next();
				
				System.out.println("Input new member Phone!!");
				String memPhone = scanner.next();
				
				Member newMember = new Member(memId, memPw, memMail, memPhone);
				
				centerDB.addNewMember(newMember);
				
				break;

			case 2:
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
				
				Member currentMember = new Member(memId, memPw, null, null);
				
				centerDB.searchMember(currentMember);
				
				break;
				
			case 99:
				systemFlag = false;
				System.out.println("프로그램 종료");
			}
		}
		
		
		scanner.close();
		
		
	}

}
