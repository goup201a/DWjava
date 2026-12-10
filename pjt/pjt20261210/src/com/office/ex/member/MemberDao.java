package com.office.ex.member;

import java.util.ArrayList; // 오류: import 누락!!
import java.util.List; 

public class MemberDao { // DB 통신 업무 - 냉장고 담당 막내
	
	List<MemberDto> members = new ArrayList<MemberDto>();

	public int insertNewMember(MemberDto memberDto) {
		
		members.add(memberDto);
		
		for (int i = 0; i < members.size(); i++) {
			
			if (members.get(i).getMemId().equals(memberDto.getMemId())) { // memberDto.getMemId가 아니라 (memberDto).getMemId로 되어있었음
				return 1; // 성공
			}
			
		}
		
		return 0; // 실패
	} 
	
	public int searchMemberByMemIdAndMemPw(MemberDto memberDto2) {
		
		for(int i = 0; i < members.size(); i++) { // for 문 초기값 오타 1 -> i
			
			if (
				members.get(i).getMemId().equals(memberDto2.getMemId())
				&&
				members.get(i).getMemPw().equals(memberDto2.getMemPw())
				) {
				return 1;
			}
				
			
		}
		
		return 0;
		
	}
	
	

}
