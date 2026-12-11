package com.office.ex.member;

public class MemberDto { //Date transform object - 데이터를 운반해주는 오브젝트 - 주문서 종이
	
	private String memId;
	private String memPw;
	private String memMail;
	private String memPhone;
	
	public MemberDto() {
	}
	
	
	public MemberDto(String memId, String memPw, String memMail, String memPhone) {
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone; // 인자를 받아 매개변수에 넣고 그것을 MemberDto 클래스의 멤버 변수에 넣는다
	}

	
	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}

	public String getMemPw() {
		return memPw;
	}

	public void setMemPw(String memPw) {
		this.memPw = memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public void setMemMail(String memMail) {
		this.memMail = memMail;
	}

	public String getMemPhone() {
		return memPhone;
	}

	public void setMemPhone(String memPhone) {
		this.memPhone = memPhone;
	}
	
	
	

}
