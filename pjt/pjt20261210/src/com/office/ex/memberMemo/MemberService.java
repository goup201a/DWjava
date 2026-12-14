package com.office.ex.memberMemo;

public class MemberService {

	MemberDao memberDao = new MemberDao();
	
	private String loginId;

	
	public int signUp(MemberDto memberDto) { 

		return memberDao.insertNewMember(memberDto);
		
	}

	public int signIn(MemberDto memberDto) { 

		int result = memberDao.searchMemberByMemIdAndMemPw(memberDto);

		if (result == 1) {
			
			loginId = memberDto.getMemId();
		}

		return result;
		
	}

	public void signout() { 
		
		loginId = null;
		
	}

	public int updateMember(MemberDto memberDto) {

		if(loginId == null) {
			return 0;
		}

		memberDto.setMemId(loginId); 

		return memberDao.updateMember(memberDto);
	}

	public int deleteMember(MemberDto memberDto) { 

		if (loginId == null) {
			return 0;
		}

		memberDto.setMemId(loginId);

		int result = memberDao.deleteMember(memberDto);

		if (result == 1) {
			loginId = null;
		}

		return result; 
		
	}

	public String getLoginId() {
		
		return loginId;
		
	}

}
