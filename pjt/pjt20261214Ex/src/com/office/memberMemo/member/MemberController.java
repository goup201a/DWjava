package com.office.memberMemo.member;

import java.util.Scanner;

import com.office.memberMemo.CurrentSignInedID;


public class MemberController {
	
	// Scanner 객체를 가리킬 수 있는 참조 변수를 선언한다.
	private Scanner scanner;
	private MemberService memberService;
	private CurrentSignInedID currentSignInedID;
	
	// 객체를 만들 때 외부에서 스캐너와 멤버서비스 객체의 참조를 전달받겠다.
	public MemberController(
			Scanner scanner, 
			MemberService memberService, 
			CurrentSignInedID currentSignInedID) {
		
		// 외부에서 전달받은 스캐너와 멤버서비스 참조를 내 필드에 저장할 것.
		this.scanner = scanner;
		this.memberService = memberService;
		this.currentSignInedID = currentSignInedID;
	}
	
	
	public void execute() {
		
		boolean memberServiceFlag = true;
		
		while (memberServiceFlag) {
			
			if (currentSignInedID.getSignInedMemberId() == null) {
				
				System.out.println("1.signup    2.signin    99.member-out");
			
			} else {
				
				System.out.println("3.signout    4.modify    5.delete    99.member-out");
			}
			
			int selectedMenuNum = scanner.nextInt();
			
			String memId;
			String memPw;
			String memMail;
			String memPhone; // 실행 동안 써야 할 정보를 입력받을 변수들
			
			switch (selectedMenuNum) {
			case 1: // 회원가입
				
				System.out.println("Input new member ID!!");
			    memId = scanner.next();

			    System.out.println("Input new member PW!!");
			    memPw = scanner.next();

			    System.out.println("Input new member MAIL!!");
			    memMail = scanner.next();

			    System.out.println("Input new member PHONE!!");
			    memPhone = scanner.next();
			    
			    memberService.signup(new MemberDto(memId, memPw, memMail, memPhone));
				
				break;

			case 2: //로그인
				
				System.out.println("Input member ID!!");
			    memId = scanner.next();

			    System.out.println("Input member PW!!");
			    memPw = scanner.next();
			    
			    
			    String signInedMemberId = 
			    		memberService.signin(new MemberDto(memId, memPw)); // 수정 이게 로그인한 결과 반환이니까 값 저장
			    
			    currentSignInedID.setSignInedMemberId(signInedMemberId);
				
				break;
				
			case 3: 
				
				currentSignInedID.setSignInedMemberId(null); // 그냥 저장된 로그인을 값을 없애버리기만 하면 됨.
				
				System.out.println("MEMBER SIGNOUT SUCCESS!!");
				
				break;
				
			case 4:
				
				break;
				
			case 5:
	
				break;
	
			case 99: // 종료
				memberServiceFlag = false;
				System.out.println("Member Service Out!!");
				break;
	
			}
			
		}
		
	}

}
