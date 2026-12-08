package com.office.center.px;

import java.util.ArrayList;

public class CenterDB {

	private ArrayList<Member> members = new ArrayList<Member>();
	
	
	//신규 회원가입 메서드
	public void addNewMember(Member member) {
		this.members.add(member); //this 빠뜨림
		
		for (int i = 0; i < members.size(); i++) {
			System.out.println(members.get(i).getMemId());
			System.out.println(members.get(i).getMemPw());
			System.out.println(members.get(i).getMemMail());
			System.out.println(members.get(i).getMemPhone());
			// 그저 확인용이긴 한데 다시 채크하기.
		}
		
	}
	
	
	//회원조회 메서드
	public void searchMember(Member member) {
		
		boolean found = false; // 발견됐는지 저장하기위한 것
		
		for (int i = 0; i < members.size(); i++) {
			if (members.get(i).getMemId().equals(member.getMemId())
				&& members.get(i).getMemPw().equals(member.getMemPw())) {
				System.out.println("회원 발견!!!");
				found = true;
			} 
		} 
		
		if (!found) {
			System.out.println("발견된 회원이 없습니다.");
		}
						
	}
		
}
