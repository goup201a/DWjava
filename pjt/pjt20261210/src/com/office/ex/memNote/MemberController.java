package com.office.ex.memNote;

import java.util.Scanner;

import com.office.ex.member.MemberService;

public class MemberController {

	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean systemFlag = true;
		
		String memId;
		String memPw;
		String memMail;
		
		MemberService memberService = new MemberService();
		
		
		while (systemFlag) {

			System.out.println("1. 회원가입    2. 로그인    3. 회원수정    4. 회원탈퇴");
			System.out.println("5. 메모작성    6. 메모수정    7. 메모삭제    8. 메모조회");
			System.out.println("9. 로그아웃    99. 종료");
			int seletedMenuNumber = scanner.nextInt();
			
			switch (seletedMenuNumber) {
			
			// 회원가입
			case 1: 
				
				System.out.println("Input your ID!");
				memId = scanner.next();
				
				System.out.println("Input your PW!");
				memPw = scanner.next();
				
				System.out.println("Input your MAIL!");
				memMail = scanner.next();
				
				MemberDto memberDto = new MemberDto(memId, memPw, memMail);
				
				
				
				
				break; 
				
		    case 2: break;  // 로그인
		    case 3: break;  // 회원수정
		    case 4: break;  // 회원탈퇴
		    case 5: break;  // 메모작성
		    case 6: break;  // 메모수정
		    case 7: break;  // 메모삭제
		    case 8: break;  // 메모조회
		    case 9: break;  // 로그아웃

		    case 99:
		    	
		        systemFlag = false;
		        System.out.println("프로그램 종료");
		        
		        break;
			
		}
		
		
		scanner.close();
		
	}
	
}
