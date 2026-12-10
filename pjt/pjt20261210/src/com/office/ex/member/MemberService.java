package com.office.ex.member;

public class MemberService { // 비즈니스 로직 처리 - 주방장

	public int signup(MemberDto memberDto, MemberDao memberDao) { // membetDto 오타 -> memberDto
			
		int result = memberDao.insertNewMember(memberDto);
		
		return result;
		
	}
		
	public int signIn(MemberDto memberDto2, MemberDao memberDao) { // membetDto2 오타 -> memberDto
		
		int result = memberDao.searchMemberByMemIdAndMemPw(memberDto2);                
		
		return result;
		
	} 

}
