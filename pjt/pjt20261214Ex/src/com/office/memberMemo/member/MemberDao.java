package com.office.memberMemo.member;

import java.util.HashMap;

public class MemberDao {
	
	HashMap<String, MemberDto> memberDB = new HashMap<String, MemberDto>();

	// 회원 정보 저장 후 확인 결과 정수로 반환
	public int insertNewMember(MemberDto memberDto) {
		
		// 멤버DB라는 저장소에 저장하기
		memberDB.put(memberDto.getMemId(), memberDto);
		
		//만약 멤버 저장소를 조회해서 memberDto(입력한 값이) 제대로 저장되어 조회가 된다면? 1을 반환하고 아니면 0을 반환
		return memberDB.get(memberDto.getMemId()) != null ? 1 : 0;
	
	}

	// 저장된 회원 정보 조회 후 조회된 결과를 반환 시킴
	public MemberDto selectMemberByMemId(String memId) {
		
		// 전달받은 아이디를 key로 회원 정보를 조회 후
		MemberDto memberDto = memberDB.get(memId);
		
		// 조회한 회원 정보를 반환 혹은 null을 반환함
		return memberDto;
	}
	
	

}
