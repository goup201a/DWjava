package com.office.memberMemo;

import java.util.Scanner;

import com.office.memberMemo.member.MemberController;
import com.office.memberMemo.member.MemberDao;
import com.office.memberMemo.member.MemberService;
import com.office.memberMemo.memo.MemoController;

public class MenuController {
	
	// 프로그램 실행 메서드
	public void execute() {
		
		
		// 사용자가 입력을 하기 위해 스캐너 객체 생성
		Scanner scanner = new Scanner(System.in);
		// 프로그램 종료를 위한 깃발 변수
		boolean systemFlag = true;
		
		CurrentSignInedID currentSignInedID = new CurrentSignInedID();
		
		
		// 회원 정보를 저장하고 조회할 DAO 객체 생성
		// 더미 데이터와 MemberService가 같은 DAO를 사용해야 하므로
		// 별도의 참조 변수(memberDao)에 저장해 둔다.
		MemberDao memberDao = new MemberDao();
		
		MemberController memberController = 
				new MemberController(
						scanner,  // 사용자 입력에 사용할 Scanner 전달
						new MemberService(memberDao),  // 위에서 생성한 DAO를 Service에 전달
						currentSignInedID); // 로그인 상태를 관리하는 객체 전달
		
		// 테스트용 회원 정보가 담긴 DumyData 객체 생성
		DumyData dumyData = new DumyData();
		
		// 위에서 생성한 DAO에 테스트용 회원 정보를 미리 저장
		// MemberService가 사용하는 DAO와 동일한 객체
		dumyData.injectDumydata(memberDao);
		
		// 무한반복문으로 실행 시작 (깃발이 false가 될 때 끝날 예정)
		while (systemFlag) {
			
			// 1. 멤버    2.메모    99. 종료
			
			if (currentSignInedID.getSignInedMemberId() == null) {
				
				System.out.println("1.Member    99.Shutdown");
				
			} else {
				
				 System.out.println("1. Member    2.Memo    99.Shutdown");
				
			}
			
			int seletedMenuNum = scanner.nextInt();
			
			
			switch (seletedMenuNum) {
			
			// 멤버 서비스
			case 1:
				
				memberController.execute();
				
				break;

			// 메모 서비스
			case 2:
				
			// 	MemoController.execute();
				
				break;
				
				
			// 종료
			case 99:
				systemFlag = false;
				System.out.println("Goot Bye~");
				
	
				break;
				
				
			}
			
			
		}
		
	}
	
}
