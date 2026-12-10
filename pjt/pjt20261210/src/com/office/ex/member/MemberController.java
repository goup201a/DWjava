package com.office.ex.member;

import java.util.Scanner;

public class MemberController { // 사용자 요청 분석을 하고 MemberService에 넘김 - 카운터

	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean systemFlag = true; // 프로그램 종료를 위한 깃발 기준
		
		String memId;
		String memPw;
		String memMail;
		String memPhone; // 사용자가 입력한 값을 담기위한 임시 변수
		
		MemberService memberService = new MemberService();
		MemberDao memberDao = new MemberDao(); // 여기 부분 설명 필요. 담은 적이 없는데 무슨 역할을 함?
		
		while (systemFlag) {
			System.out.println("1.회원가입   2.로그인    3. 정보수정    4. 회원 탈퇴    99.shutdown");
			int selectedMenuNumber = scanner.nextInt();
			
			switch (selectedMenuNumber) {
				case 1: // 회원가입
					
					System.out.println("Input new member ID!!");
					memId = scanner.next(); 
					
					
					System.out.println("Input new member PW!!");
					// memPw = scanner.next(); 
					while (true) {
						memPw = scanner.next(); 
						if (memPw.length() >= 4 && memPw.length() <=12) { // 문자열 크기는.length
							System.out.println("PW input success!");
							break;
						} else {
							System.out.println("Retry PW / 4 ~ 12 chars");
						}
			
					}
			
					System.out.println("Input new member MAIL!!");
					memMail = scanner.next();
					
					System.out.println("Input new member PHONE!!");
					memPhone = scanner.next();
					
					MemberDto memberDto = new MemberDto(memId, memPw, memMail, memPhone);
					
					int resultForSignUp = memberService.signup(memberDto, memberDao); // 업무 지시를 저 클래스로 위임                        
					// 반환한 회원 가입에 대한 정보를 저장
					// 성공하면 0부터 큰 숫자를 주고 아니면 0이하의 숫자를 줌
					
					if (resultForSignUp > 0) { // MMI(머신 투 머신 인터페이스): controller <--> service
						System.out.println("SIGNUP SUCCESS!!");
					} else {
						System.out.println("SIGNUP FAIL!!");
					}
					
					break;
	
				case 2: // 로그인
					
					System.out.println("Input member ID!!");
					memId = scanner.next();
					
					System.out.println("Input member PW!!");
					memPw = scanner.next();
					
					MemberDto memberDto2 = new MemberDto(memId, memPw, null, null);
					
					int resultForSignIn = memberService.signIn(memberDto2, memberDao); //memberSevice 오타 -> memberService 
					
					if (resultForSignIn > 0) {
						System.out.println("SIGNIN SUCCESS!!");
						
					} else {
						System.out.println("SINGIN FAIL!!");
					}
					
					break;
					
				case 3: // 회원정보수정
					
					System.out.println("Input member ID!!");
					memId = scanner.next();
					
					System.out.println("Input member PW!!");
					memPw = scanner.next(); // 사용자가 입력했을 때
					
					MemberDto memberDto3 = new MemberDto(memId, memPw, null, null);
					
					int resultForSignIn = memberService.signIn(memberDto3, memberDao);
					
					if (resultForSignIn > 0) {
						System.out.println("SIGNIN SUCCESS!!");
						
					} else {
						System.out.println("SINGIN FAIL!!");
					}
					
					
					
					break;
					
				case 4: // 회원 탈퇴
					
					
					
					break;
					
				case 99: // 시스템 종료
					systemFlag = false;
					System.out.println("Shut down!");
					
					break;
					
			}
			
		}
		
		
		
		scanner.close();
		
	}
	
}
