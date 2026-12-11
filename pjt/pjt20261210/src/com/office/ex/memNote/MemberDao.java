package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MemberDao {

	// 회원 정보 저장소 (Key: 회원 ID / Value: 회원 객체)
	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>(); 
	

	/**
     * 회원가입 - 회원 정보 저장
     * 전달받는 데이터 : 가입할 회원의 정보 객체
     * 기능 : ID 중복 검사 후 새로운 회원 정보 저장
     *  1 = 저장 성공 / 0 = ID 중복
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
	
	
	/**
     * 로그인 - 회원 정보 검증
     * 전달받는 데이터 : 사용자가 입력한 ID와 비밀번호를 담은 객체
     * 기능 : 저장된 회원을 ID로 찾고 비밀번호가 일치하는지 확인
     * 1 = 인증 성공 / 0 = ID 또는 비밀번호 불일치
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
	
	
	/**
     * 회원정보 수정 - 기존 회원 정보 교체
     * 전달받는 데이터 : 기존 회원 ID와 새로운 비밀번호, 이메일을 담은 객체
     * 기능 : 해당 ID의 회원이 존재하는지 확인 후 회원 정보 교체
     * 1 = 수정 성공 / 0 = 해당 회원 없음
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

	
	/**
     * 회원탈퇴 - 회원 정보 삭제
     * 전달받는 데이터 : 삭제할 회원의 ID를 담은 객체
     * 기능 : 해당 ID의 회원이 존재하는지 확인 후 회원 정보 삭제
     * 1 = 삭제 성공 / 0 = 삭제할 회원이 해당사항 없음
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
