package com.office.ex.memberMemo;

import java.util.Scanner;

import java.util.ArrayList;

public class MemberController {

	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean systemFlag = true;
		
		String memId;
		String memPw;
		String memMail;
		
		MemberService memberService = new MemberService();
        MemoService memoService = new MemoService();
		
		String memoContent;
		int memoNum;
		
		while (systemFlag) {

			System.out.println("1. 회원가입    2. 로그인    3. 회원수정    4. 회원탈퇴");
			System.out.println("5. 메모작성    6. 메모수정    7. 메모삭제    8. 메모조회");
			System.out.println("9. 로그아웃    99. 종료");
			int seletedMenuNumber = scanner.nextInt();
			
			switch (seletedMenuNumber) {
			
			case 1: 
				
				System.out.println("Input your ID!");
				memId = scanner.next();
				
				System.out.println("Input your PW!");
				memPw = scanner.next();
				
				System.out.println("Input your MAIL!");
				memMail = scanner.next();
				
				MemberDto memberDto = new MemberDto(memId, memPw, memMail);

				int resultForSignUp = memberService.signUp(memberDto);
				
				if (resultForSignUp == 1) {
			        System.out.println("SIGNUP SUCCESS!!");
			    } else {
			        System.out.println("SIGNUP FAIL!!");
			    }
				
				break; 

			case 2: 

			    System.out.println("Input your ID!");
			    memId = scanner.next();

			    System.out.println("Input your PW!");
			    memPw = scanner.next();

			    MemberDto memberDto2 = new MemberDto(memId, memPw, null);

			    int resultForSignIn = memberService.signIn(memberDto2);

			    if (resultForSignIn == 1) {
			        System.out.println("SIGNIN SUCCESS!!");
			    } else {
			        System.out.println("SIGNIN FAIL!!");
			    }

			    break;

			case 3: 

			    System.out.println("Input your NEW PW!");
			    memPw = scanner.next();

			    System.out.println("Input your NEW MAIL!");
			    memMail = scanner.next();

			    MemberDto memberDto3 = new MemberDto(null, memPw, memMail);

			    int resultForUpdate = memberService.updateMember(memberDto3);

			    if (resultForUpdate == 1) {
			        System.out.println("UPDATE SUCCESS!!");
			    } else {
			        System.out.println("UPDATE FAIL!!");
			    }

			    break;

			case 4: 

			    MemberDto memberDto4 = new MemberDto(null, null, null);

			    int resultForDelete = memberService.deleteMember(memberDto4);

			    if (resultForDelete == 1) {
			        System.out.println("DELETE SUCCESS!!");
			    } else {
			        System.out.println("DELETE FAIL!!");
			    }

			    break;

			case 5: 

			    memId = memberService.getLoginId();

			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    System.out.println("Input your MEMO!");
			    scanner.nextLine(); 
			    memoContent = scanner.nextLine();

			    MemoDto memoDto = new MemoDto(0, memoContent);

			    int resultForMemo = memoService.writeMemo(memId, memoDto);

			    if (resultForMemo == 1) {
			        System.out.println("MEMO WRITE SUCCESS!!");
			    } else {
			        System.out.println("MEMO WRITE FAIL!!");
			    }

			    break;

			case 6: 

			    memId = memberService.getLoginId();

			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    System.out.println("Input your MEMO NUMBER!");
			    memoNum = scanner.nextInt();

			    System.out.println("Input your NEW MEMO!");
			    scanner.nextLine();
			    memoContent = scanner.nextLine();

			    MemoDto memoDto2 = new MemoDto(memoNum, memoContent);

			    int resultForMemoUpdate = memoService.updateMemo(memId, memoDto2);

			    if (resultForMemoUpdate == 1) {
			        System.out.println("MEMO UPDATE SUCCESS!!");
			    } else {
			        System.out.println("MEMO UPDATE FAIL!!");
			    }

			    break;

			case 7: 

			    memId = memberService.getLoginId();

			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    System.out.println("Input your MEMO NUMBER!");
			    memoNum = scanner.nextInt();

			    MemoDto memoDto3 = new MemoDto(memoNum, null);

			    int resultForMemoDelete = memoService.deleteMemo(memId, memoDto3);

			    if (resultForMemoDelete == 1) {
			        System.out.println("MEMO DELETE SUCCESS!!");
			    } else {
			        System.out.println("MEMO DELETE FAIL!!");
			    }

			    break;

			case 8: 

			    memId = memberService.getLoginId();

			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    ArrayList<MemoDto> savedMemos = memoService.searchMemos(memId);

			    if (savedMemos == null || savedMemos.size() == 0) {
			        System.out.println("NO MEMOS!!");
			        break;
			    }

			    for (int i = 0; i < savedMemos.size(); i++) {

			        MemoDto savedMemo = savedMemos.get(i);

			        System.out.println("MEMO NUMBER : " + savedMemo.getMemoNum());
			        System.out.println("MEMO CONTENT : " + savedMemo.getMemoContent());
			        System.out.println("--------------------");
			    }

			    break;

		    case 9: 

		        memberService.signout();

		        System.out.println("SIGNOUT SUCCESS!!");

		        break;

		    case 99: 
		    	
		        systemFlag = false;
		        System.out.println("프로그램 종료");
		        
		        break;
			
		}

		} 
        scanner.close();
		
	}

}
