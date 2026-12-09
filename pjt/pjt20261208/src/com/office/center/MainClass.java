package com.office.center;

import java.util.Scanner;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CenterDB centerDB = new CenterDB(); // 하나의 객체 안에 똑같은 DB를 쓰게 만들기
		
		while (systemFlag) { // 시스템이 하나만 하고 종료되면 안되니까 계속 반복시키기
			
			System.out.println("1. 회원등록    2. 회원조회    99. 시스템종료");
			int seletedMenuNum = scanner.nextInt();
			
			String memId;
			String memPw; // 잠깐 살아있는 지역 변수 선언
			
			switch (seletedMenuNum) {
			case 1:
				//회원등록
				
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
				
				System.out.println("Input new member MAIL!!");
				String memMail = scanner.next();
				
				System.out.println("Input new member PHONE!!");
				String memPhone = scanner.next();
				
				Member newMember = new Member(memId, memPw, memMail, memPhone);
				
				// CenterDB centerDB = new CenterDB();  새 객체 생성을 아싸리 밖에서 하기
				centerDB.addNewMember(newMember);
				
				break;

			case 2:
				//회원조회
				
				System.out.println("Input current member ID!!");
				memId = scanner.next();

				System.out.println("Input current member PW!!");
				memPw = scanner.next();
				
				Member currentMember = new Member(memId, memPw, null, null);
				
				// CenterDB centerDB2 = new CenterDB();
				centerDB.searchMember(currentMember);
				
				break;
				
			case 99:
				System.out.println("System out! Good bye~");
				systemFlag = false;
				
				break;
				
			}
			
		}

		scanner.close();
		
	}
	
}
