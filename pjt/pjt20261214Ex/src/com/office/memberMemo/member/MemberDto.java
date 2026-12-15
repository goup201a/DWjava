package com.office.memberMemo.member;

public class MemberDto {

	String memId;
	String memPw;
	String memMail;
	String memPhone;
	
	public MemberDto() {
		
	}

	// 회원가입용 생성자
	public MemberDto(String memId, String memPw, String memMail, String memPhone) {
		super();
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone;
	}
	
	// 로그인용 생성자
	public MemberDto(String memId, String memPw) {
		super();
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone;
	}

	// Get, Set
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
