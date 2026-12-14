package com.office.ex.memberMemo;

import java.util.Scanner;

import java.util.ArrayList;

public class MemberController {

	
	// 실행
	public void execute() {
		
		Scanner scanner = new Scanner(System.in);
		
		boolean systemFlag = true;
		
		String memId; // 회원 아이디
		String memPw; // 회원 비밀번호
		String memMail; // 회원 이메일
		
		MemberService memberService = new MemberService(); // 회원 서비스 객체 생성 및 재사용!
        MemoService memoService = new MemoService(); // 메모 서비스 객체 생성 및 재사용!
		
		String memoContent; // 메모 내용
		int memoNum;  // 메모 번호
		
		while (systemFlag) { // 종료 전까지 메뉴 반복

			System.out.println("1. 회원가입    2. 로그인    3. 회원수정    4. 회원탈퇴");
			System.out.println("5. 메모작성    6. 메모수정    7. 메모삭제    8. 메모조회");
			System.out.println("9. 로그아웃    99. 종료");
			int seletedMenuNumber = scanner.nextInt(); // 메뉴 번호 입력
			
			switch (seletedMenuNumber) { // 선택한 메뉴에 따라 분기점 찍기
			
			// 회원가입
			case 1: 
				
				System.out.println("Input your ID!");
				memId = scanner.next();
				
				System.out.println("Input your PW!");
				memPw = scanner.next();
				
				System.out.println("Input your MAIL!");
				memMail = scanner.next();
				
				// 인증을 마친 값을 가져와서 돌아와 결과 확인    // 가입 정보를 DTO에 담음
				int resultForSignUp = memberService.signUp(new MemberDto(memId, memPw, memMail));
				
				if (resultForSignUp == 1) {
			        System.out.println("SIGNUP SUCCESS!!");
			    } else {
			        System.out.println("SIGNUP FAIL!!");
			    }
				
				break; 

			// 로그인
			case 2: 

			    System.out.println("Input your ID!");
			    memId = scanner.next();

			    System.out.println("Input your PW!");
			    memPw = scanner.next();

			    
			    
			    // 결과 확인                               // 상자 담기
			    int resultForSignIn = memberService.signIn(new MemberDto(memId, memPw, null));

			    if (resultForSignIn == 1) {
			        System.out.println("SIGNIN SUCCESS!!");
			    } else {
			        System.out.println("SIGNIN FAIL!!");
			    }

			    break;

			// 회원수정
			case 3:
				
			    System.out.println("Input your NEW PW!");
			    memPw = scanner.next();

			    System.out.println("Input your NEW MAIL!");
			    memMail = scanner.next();
			    
			    // 상자 담기
			    MemberDto memberDto3 = new MemberDto(null, memPw, memMail);
			    
			    // 결과 확인
			    int resultForUpdate = memberService.updateMember(memberDto3);

			    if (resultForUpdate == 1) {
			        System.out.println("UPDATE SUCCESS!!");
			    } else {
			        System.out.println("UPDATE FAIL!!");
			    }

			    break;

			// 회원탈퇴
			case 4: 
				
				// 상자 담기
			    MemberDto memberDto4 = new MemberDto(null, null, null);
			    
			    // 결과 확인
			    int resultForDelete = memberService.deleteMember(memberDto4);

			    if (resultForDelete == 1) {
			        System.out.println("DELETE SUCCESS!!");
			    } else {
			        System.out.println("DELETE FAIL!!");
			    }

			    break;

			    
			// 메모작성
			case 5: 
				
				// service에서 loginid를 가져와서 로그인 됐는지 확인
			    memId = memberService.getLoginId();

			    // 로그인하지 않았는지 확인
			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break; // 안됐으면 바로 분기 종료
			    }
			    
			    System.out.println("Input your MEMO!");
			    scanner.nextLine(); 
			    memoContent = scanner.nextLine();

			    // 임시 번호 0과 메모 내용을 DTO에 담기
			    MemoDto memoDto = new MemoDto(0, memoContent);

			    // 해당 기능을 요청하고 성공·실패 결과 받기
			    int resultForMemo = memoService.writeMemo(memId, memoDto);

			    // 처리 여부 확인
			    if (resultForMemo == 1) { 
			        System.out.println("MEMO WRITE SUCCESS!!");
			    } else {
			        System.out.println("MEMO WRITE FAIL!!");
			    }

			    break;

			// 메모수정
			case 6: 
				
				// ID 가져오기
			    memId = memberService.getLoginId();

			    // 로그인 안됐으면 즉시 종료
			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    System.out.println("Input your MEMO NUMBER!");
			    memoNum = scanner.nextInt();

			    System.out.println("Input your NEW MEMO!");
			    scanner.nextLine();
			    memoContent = scanner.nextLine();

			    // 수정할 번호와 새 내용을 DTO에 담음
			    MemoDto memoDto2 = new MemoDto(memoNum, memoContent);
			    
			    // 해당 기능을 요청하고 결과 확인
			    int resultForMemoUpdate = memoService.updateMemo(memId, memoDto2);

			    if (resultForMemoUpdate == 1) {
			        System.out.println("MEMO UPDATE SUCCESS!!");
			    } else {
			        System.out.println("MEMO UPDATE FAIL!!");
			    }

			    break;

			    
			// 메모삭제
			case 7: 

				// 역시 ID 가져오기
			    memId = memberService.getLoginId();

			    // 안됐으면 바로 빠꾸
			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    System.out.println("Input your MEMO NUMBER!");
			    memoNum = scanner.nextInt();

			    // 삭제할 메모 번호만 DTO에 담기
			    MemoDto memoDto3 = new MemoDto(memoNum, null);

			    // 요청하고 결과 받기
			    int resultForMemoDelete = memoService.deleteMemo(memId, memoDto3);

			    if (resultForMemoDelete == 1) {
			        System.out.println("MEMO DELETE SUCCESS!!");
			    } else {
			        System.out.println("MEMO DELETE FAIL!!");
			    }

			    break;

			    
			// 메모조회
			case 8: 

				// 로그인 회원 ID
			    memId = memberService.getLoginId();

			    // 역시 빠꾸
			    if (memId == null) {
			        System.out.println("PLEASE SIGN IN FIRST!!");
			        break;
			    }

			    // // 메모 목록이 없거나 비었는지 확인
			    ArrayList<MemoDto> savedMemos = memoService.searchMemos(memId);

			    // 없으면 바로 빠꾸
			    if (savedMemos == null || savedMemos.size() == 0) {
			        System.out.println("NO MEMOS!!");
			        break;
			    }

			    // // 메모 목록 처음부터 순회
			    for (int i = 0; i < savedMemos.size(); i++) {

			    	// 현재 인덱스의 메모 DTO 가져오기
			        MemoDto savedMemo = savedMemos.get(i);

			        // 메모 내용 출력
			        System.out.println("MEMO NUMBER : " + savedMemo.getMemoNum());
			        System.out.println("MEMO CONTENT : " + savedMemo.getMemoContent());
			        System.out.println("--------------------"); // 못생겼으니 밑으로 깔자
			    }

			    break;

			    
			    
			// 로그아웃
		    case 9: 

		        memberService.signout();

		        System.out.println("SIGNOUT SUCCESS!!");

		        break;

		    // 프로그램 종료
		    case 99: 
		    	
		        systemFlag = false;
		        System.out.println("프로그램 종료");
		        
		        break;
			
		}

			
		} 
		
        scanner.close();
		
        
	}

	
}
