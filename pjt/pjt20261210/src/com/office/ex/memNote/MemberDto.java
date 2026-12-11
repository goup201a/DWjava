package com.office.ex.memNote;

public class MemberDto {

	
	// 인스턴스 변수 (멤버 변수)
	private String memId;
	private String memPw;
	private String memMail;
	
	
	public MemberDto() {
	}	
	
	// 정보 담아갈 상자
	public MemberDto(String memId, String memPw, String memMail) {
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
	}

	
	// Getter, Setter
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
	
	
}

