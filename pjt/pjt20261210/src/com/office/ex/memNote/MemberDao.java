package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MemberDao {

	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>(); // Value에 MemberDto로 값을 담아줄 준비를 한다. 
	
	
	  public int insertNewMember(MemberDto memberDto) { //회원 가입

	        // 이미 존재하는 ID라면 가입 실패
	        if (members.containsKey(memberDto.getMemId())) {
	            return 0;
	        }

	        // 새로운 회원 정보 저장
	        members.put(memberDto.getMemId(), memberDto);

	        return 1;
	    }
	
	
	public int searchMemberByMemIdAndMemPw(MemberDto memberDto) { //회원 조회
		
		if (!members.containsKey(memberDto.getMemId())) { // 만약 members에 입력한 ID과 존재하지 않다면
			return 0; 
		}
		
		MemberDto savedMember = members.get(memberDto.getMemId()); //저장소에서 기존 회원 정보를 가져와 새 참조변수에 담기
		
//		String inputPw = memberDto.getMemPw();
//		String savedPw = savedMember.getMemPw();
//		
//		if (inputPw.equals(savedPw)) {
//			return 1;								변수를 사용한 쉬운 예제
//		}
		
		if (memberDto.getMemPw().equals(savedMember.getMemPw())) { // 변수를 메서드를 활용한 실무 예제
			return 1;
		}
		
		return 0;
		
	}
	
	public int updateMember(MemberDto memberDto) { // 회원 수정

	    // 회원이 존재하지 않으면 수정 실패
	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }

	    // 회원 정보 덮어쓰기
	    members.put(memberDto.getMemId(), memberDto);

	    return 1;
	}

	
	public int deleteMember(MemberDto memberDto) { // 회원 삭제
		
		// 회원이 존재하지 않으면 수정 실패
	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }
	    
	    members.remove(memberDto.getMemId()); 
	    
	    return 1;
	    
	}
	
	
	
}
