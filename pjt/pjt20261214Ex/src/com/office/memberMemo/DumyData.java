package com.office.memberMemo;

import com.office.memberMemo.member.MemberDao;
import com.office.memberMemo.member.MemberDto;

public class DumyData {
	

	// 더미 데이터 회원
	private String[] memIds = {"gildong", "chanho"};
	private String[] memPws = {"1234", "0000"};
	private String[] memMails = {"gildong@gmail.com", "chanho@naver.com"};
	private String[] memPhones = {"010-1234-5678", "010-9012-3456"};

	
	/*
	 * [더미 데이터 저장]
	 * 역할 : 테스트용 회원 정보 미리 저장
	 * 입력 : 회원 정보를 저장할 MemberDao 객체
	 * 처리 : 배열의 회원 정보를 DTO로 생성하여 DAO에 저장
	 * 출력 : 반환값 없음(void)
	 */
	public void injectDumydata(MemberDao memberDao) {
		
		// 회원 수만큼 반복 (ID)
		for (int i = 0; i < memIds.length; i++) {
			
			// 각 배열의 동일한 인덱스에서 회원 정보를 꺼내 저장
			memberDao.insertNewMember(
					new MemberDto(memIds[i], memPws[i], memMails[i], memPhones[i])
					);
			
		}
		
		
	}
	
	
}
