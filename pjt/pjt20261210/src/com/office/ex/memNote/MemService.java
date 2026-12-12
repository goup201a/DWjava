package com.office.ex.memNote;

public class MemService {

	MemberDao memberDao = new MemberDao();
	
	String loginId;
	
	
	/**
	 * [회원가입]
	 * 역할 : 회원가입 요청을 처리한다.
	 * 입력 : memberDto (가입할 회원 정보)
	 * 처리 : MemberDao에 회원 정보 저장을 요청한다.
	 * 출력 : 가입 성공 1, 실패 0
	 */
	
	public int signUp(MemberDto memberDto) { //회원가입
		
		memberDao.insertNewMember(memberDto);
		
		return memberDao.insertNewMember(memberDto);
		
	}
	
	public int signIn(MemberDto memberDto) { //로그인
		
		int result = memberDao.searchMemberByMemIdAndMemPw(memberDto);
		
		if (result == 1) {
			
			loginId = memberDto.getMemId();
		}
		
		
		return result;
		
	}
	
	public void signout() { // 로그아웃,  반환값 없음
		
		loginId = null;
		
	}
	
	public int updateMember(MemberDto memberDto) { // 회원 수정
		
		if(loginId == null) {
			return 0;
		}
		
		memberDto.setMemId(loginId); 
		
		return memberDao.updateMember(memberDto);
	}
	
	public int deleteMember(MemberDto memberDto) { // 회원 탈퇴
		
		if (loginId == null) {
			return 0;
		}
		
		memberDto.setMemId(loginId);
		
		int result = memberDao.deleteMember(memberDto);
		
		if (result == 1) {
			loginId = null;
		}
		
		return result; // 회원 탈퇴 성공이니까 1 반환
		
		
		
	}
	
	
}
