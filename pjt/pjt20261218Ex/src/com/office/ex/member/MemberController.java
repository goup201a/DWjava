package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Input your member ID!!");
		String memId = scanner.next();
		
		System.out.println("Input your member PW!!");
		String memPw = scanner.next();
		
		System.out.println("Input your member MAIL!!");
		String memMail = scanner.next();
		
		MemberDto memberDto = new MemberDto(memId, memPw, memMail);
		
		MemberService memberService = new MemberService();
		
		memberService.signup(memberDto);
		
		
		scanner.close();
		
		
	}

}
