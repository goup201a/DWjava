package com.office.center.px;

public class Member {
	

	//속성
	private String memId; //private 까먹음
	private String memPw;
	private String memMail;
	private String memPhone;
	
	
	//생성자
	public Member(String memId, String memPw, String memMail, String memPhone) {
		super();
		this.memId = memId;
		this.memPw = memPw;
		this.memMail = memMail;
		this.memPhone = memPhone;
	}
	
	
	//메서드
	public void printMemInfo() {
		System.out.println("MemId: " + memId);
		System.out.println("MemPw: " + memPw);
		System.out.println("MemMail: " + memMail);
		System.out.println("MemPhone: " + memPhone);
	}


	//get 메서드
	public String getMemId() {
		return memId;
	}

	public String getMemPw() {
		return memPw;
	}

	public String getMemMail() {
		return memMail;
	}

	public String getMemPhone() {
		return memPhone;
	}
	
	//get / set 메서드
	
}
