package com.office.center;

import java.util.ArrayList;

public class CenterDB {
	
	private ArrayList<Member> members = new ArrayList<Member>();
	// Member 클래스로 생성된 객체들만 들어갈 수 있는 members 크기가 늘어나는 새 리스트 생성
	
	
	//신규 회원 가입 메서드
	public void addNewMember(Member member) {
		this.members.add(member);
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
		}
		
	}
	
	//회원 정보 조회 메서드
	public void searchMember(Member member) {
		
//		for (int i = 0; i < members.size(); i++) {
//			
//			if (
//			members.get(i).getMemId().equals(member.getMemId())
//			&&
//			members.get(i).getMemPw().equals(member.getMemPw())
//				) {
//				System.out.println("회원 찾았다!!");
//				
//				System.out.println(members.get(i).getMemMail());
//				System.out.println(members.get(i).getMemPhone());
//				
//				
//			} else {
//				System.out.println("회원 못찾았다!!");
//			}
		
		 boolean found = false; // 회원을 찾았는지 기억하는 변수

		    for (int i = 0; i < members.size(); i++) { // 모든 회원 검사

		        if (members.get(i).getMemId().equals(member.getMemId())
		            && members.get(i).getMemPw().equals(member.getMemPw())) {

		            System.out.println("회원 찾았다!!"); // 일치하는 회원 발견
		            found = true; // 찾았다는 사실 기록
		            break; // 반복문 종료
		        }
		    }

		    if (!found) { // 반복문이 끝났는데도 찾지 못했다면
		        System.out.println("회원 못찾았다!!");
		    }
			
		}
		
}
	
	

//	public static void main(String[] args) {
//		
//		ArrayList<String> list = new ArrayList<String>();
//		// 스트링의 문자 데이터만 들어갈 수 있음 (제네릭 타입)
//		
//		//추가
//		list.add("hello"); //index 0
//		// ["hello"]
//		list.add("good"); //index 1
//		// ["hello", "good"]
//		list.add("morning"); //index 2
//		// ["hello", "good", "morning"]
//		//크기가 내 마음대로 add를 활용해 늘릴 수 있음
//		
//		for (int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//		}
//		// ["hello", "good", "morning"]
//		
//		list.add("afternoon");
//		for (int i = 0; i < list.size(); i++) {
//			System.out.println(list.get(i));
//		}
//		
//		
//		//삭제
//		list.remove(1); // index 넘버를 기입해주면 삭제됨
//		// ["hello", "good", "morning"]
//		list.remove(2);
//		// ["hello", "good", "morning"]
//		list.remove(list.size() - 1);
//		// ["hello", "good", "morning"]
//		
//	}
