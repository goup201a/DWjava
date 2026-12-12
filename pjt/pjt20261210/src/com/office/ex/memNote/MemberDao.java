package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MemberDao {

	// 회원 정보 저장소 (Key: 회원 ID / Value: 회원 객체)
	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>(); 
	

	/*
	 * [회원가입]
	 * 역할 : 새로운 회원 정보를 저장한다.
	 * 입력 : memberDto (가입할 회원 정보)
	 * 처리 : 회원 ID의 중복 여부를 확인하고,
	 *       중복되지 않았다면 회원 정보 저장
	 * 출력 : 가입 성공 1, 실패 0
	 */
	
	public int insertNewMember(MemberDto memberDto) {
		
		 // 이미 존재하는 ID라면 가입 실패
	   if (members.containsKey(memberDto.getMemId())) {
	       return 0;
	        }

	        // 새로운 회원 정보 저장
	   members.put(memberDto.getMemId(), memberDto);

	       return 1;
	       
	    }
	
	
	/*
	 * [로그인 정보 확인]
	 * 역할 : 입력받은 회원 정보가 저장된 정보와 일치하는지 확인한다.
	 * 입력 : memberDto (입력받은 회원 ID와 비밀번호)
	 * 처리 : 회원 ID로 저장된 회원 정보를 가져오고,
	 *       입력받은 비밀번호와 저장된 비밀번호를 비교한다.
	 * 출력 : 인증 성공 1, 실패 0
	 */
	
	public int searchMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		if (!members.containsKey(memberDto.getMemId())) {
			return 0; 
		}
		
		MemberDto savedMember = members.get(memberDto.getMemId()); 
	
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
	
	
	/*
	 * [회원정보 수정]
	 * 역할 : 저장된 회원 정보를 변경한다.
	 * 입력 : memberDto (회원 ID와 새로운 회원 정보)
	 * 처리 : 해당 회원의 존재 여부를 확인하고,
	 *       기존 회원 객체를 새로운 회원 객체로 교체한다.
	 * 출력 : 수정 성공 1, 실패 0
	 */
	
	public int updateMember(MemberDto memberDto) { // 회원 수정

	    // 회원이 존재하지 않으면 수정 실패
	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }

	    // 회원 정보 덮어쓰기
	    members.put(memberDto.getMemId(), memberDto);

	    return 1;
	}

	
	/*
	 * [회원탈퇴]
	 * 역할 : 저장된 회원 정보를 삭제한다.
	 * 입력 : memberDto (탈퇴할 회원 ID가 담긴 객체)
	 * 처리 : 해당 회원의 존재 여부를 확인하고,
	 *        회원 ID를 Key로 사용하여 회원 정보를 삭제한다.
	 * 출력 : 삭제 성공 1, 실패 0
	 */
	
	public int deleteMember(MemberDto memberDto) { // 회원 삭제
		
		// 회원이 존재하지 않으면 수정 실패
	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }
	    
	    members.remove(memberDto.getMemId()); 
	    
	    return 1;
	    
	}
	
}
