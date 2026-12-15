package com.office.memberMemo.member;

public class MemberService {
	
	private MemberDao memberDao;
	
	// 앞서 스캐너에서 했던 생성자 주입 방식
	public MemberService(MemberDao memberDao) {
		
		// 내 멤버Dao를 내 필드 선언. 이제 멤버서비스 생성자를 쓸 때 Dao도 할 수 있음
		this.memberDao = memberDao;
		
	}
	
	// 회원가입 여부 확인 후 정수 반환
	public void signup(MemberDto memberDto) {
		
		int result = memberDao.insertNewMember(memberDto);
		
		if (result > 0) {
			
			System.out.println("MEMBER SIGNUP SUCCESS!!");
			
		} else {
			
			System.out.println("MEMBER SIGNUP FAIL!!");
			
		}
		
	}

	// 여기서 void에서 String을 수정함. 로그인 상태라는걸 알려주기 위해서
	public String signin(MemberDto memberDto) {
		
		// 사용자가 입력한 아이디를 꺼내 Dao에 전달해서 ID를 조회하고 여기에 저장한다
		MemberDto selectedMemberDto =
				memberDao.selectMemberByMemId(memberDto.getMemId());
		
		// 조회한 회원 정보가 null이 아니라면
		// 해당 ID를 가진 회원이 존재함
		
		if (selectedMemberDto != null) {
			
			// 존재하니까 비교 시작. 그 회원의 비번과 입력한 비번을 대조해서 맞으면 성공
			if (selectedMemberDto.getMemPw().equals(memberDto.getMemPw())) {
				
				System.out.println("MEMBER SIGNIN SUCCESS!!");
				
				return selectedMemberDto.getMemId();
				
			} else {
				
				// 아니면 실패
				System.out.println("MEMBER SIGNIN FAIL!!");
				
				return null;
				
			}
		} else {
			
			// 만약 회원 정보가 null이라면 로그인 실패
			System.out.println("MEMBER SIGNIN FAIL!!");
			
			return null;
			
		}
		
	}

}
















