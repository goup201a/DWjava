package com.office.ex.memberMemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MemberDao {

	
	// 회원 ID를 Key, 회원 정보가 담긴 MemberDto 객체를 Value로 저장
	// 회원가입, 로그인, 회원정보 수정, 회원탈퇴에서 공통으로 사용
	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>(); 

	
	// 
	public int insertNewMember(MemberDto memberDto) {

		// 만약 저장된 리스트
	   if (members.containsKey(memberDto.getMemId())) {
	       return 0;
	        }

	   members.put(memberDto.getMemId(), memberDto);

	   return 1;
	       
	    }

	// 로그인을 위해 회원찾기
	public int searchMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		if (!members.containsKey(memberDto.getMemId())) {
			return 0; 
		}
		
		MemberDto savedMember = members.get(memberDto.getMemId()); 

		if (memberDto.getMemPw().equals(savedMember.getMemPw())) { 
			return 1;
			
		}
		
		return 0;
		
	}

	// 회원정보를 수정한 것을 요청받아 반환~
	public int updateMember(MemberDto memberDto) { 

	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }

	    members.put(memberDto.getMemId(), memberDto);

	    return 1;
	}

	
	public int deleteMember(MemberDto memberDto) { 

	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }
	    
	    members.remove(memberDto.getMemId()); 
	    
	    return 1;
	    
	}
	
}
