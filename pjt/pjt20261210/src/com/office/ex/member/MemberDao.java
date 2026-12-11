package com.office.ex.member;

import java.util.ArrayList; // 오류: import 누락!!
import java.util.List; 

public class MemberDao { // DB 통신 업무 - 냉장고 담당 막내
	
	List<MemberDto> members = new ArrayList<MemberDto>(); // MemberDto라는 클래스의 타입만 담는 List 인터페이스 변수 members에 실제 구현체인 ArrayList의 빈 객체를 생성해서 할당

	public int insertNewMember(MemberDto memberDto) { // 공개형 접근제어자에 정수 자료형 insertNewMember라는 메서드에 매개변수 MemberDto 클래스로 생성한 memberDto 객체를 담을 예정
														// 외부에서 호출 가능(public)하며, MemberDto 타입의 객체를 매개변수(memberDto)로 전달받아 새 회원을 등록하고, 그 결과로 정수(int)를 반환하는 메서드 선언
		members.add(memberDto);		// members라는 생성된 ArrayList 변수에 memberDto 객체를 저장할 것
		
		for (int i = 0; i < members.size(); i++) { // 정수형 i라는 변수에 초기값 0, i가 members의 전체 사이즈(인덱스 넘버)보다 작을 동안 i를 1씩 더하고 할당하는 반복문 생성
													// 인덱스용 정수 변수 i를 0으로 초기화하고, i가 members 리스트의 전체 데이터 개수(size)보다 작을 동안 반복하며 매 반복 후 i를 1씩 증가시킴
			
			
			if (members.get(i).getMemId().equals(memberDto.getMemId())) { // 오타수정: memberDto.getMemId가 아니라 (memberDto).getMemId로 되어있었음
																			// 만약 members 리스트의 현재 인덱스 넘버에 저장된 memberDto에서 get한 memId가 현재 memberDto라는 객체의 get한 memId가 같다면 
							
				return 1; // 성공		이 반복문이 다 실행되고 난 후 1을 반환해라
			}
			
		}
		
		return 0; // 실패		// 반복문이 인덱스 넘버를 흝으며 다 돌았는데 if 문의 조건을 충족시키지 못하면(대조해서 값이 다르다면) 0을 반환해라
	} 
	
	public int searchMemberByMemIdAndMemPw(MemberDto memberDto2) { // 외부에서 호출 가능하고, MemberDto 자료형을 가진 객체를 파라미터에 받아 아이디와 비밀번호로 회원을 조회(로그인 검증)하고 이 메서드는 결과로 정수를 반환함
		
		for(int i = 0; i < members.size(); i++) { // for 문 초기값 오타 1 -> i
													// 인덱스횽 정수 변수 i를 0으로 초기화한 상태에서 i가 members 리스트의 전체 데이터 개수보다 작을 동안 i를 1씩 증가시켜 할당하라 (인덱스 넘버가 반복문
			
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
