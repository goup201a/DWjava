package com.office.ex.memNote;

public class MemoDto {

	
	// 인스턴스
	private int memoNum;        //// 접근제한자 주의!!
	private String memoContent;
	
	
	// 생성자 (상자)
	public MemoDto() {
		
	}
	
	public MemoDto(int memoNum, String memoContent) {
		super();
		this.memoNum = memoNum;
		this.memoContent = memoContent;
	}

	

	// get, set
	public int getMemoNum() {
		return memoNum;
	}

	public void setMemoNum(int memoNum) {
		this.memoNum = memoNum;
	}

	public String getMemoContent() {
		return memoContent;
	}

	public void setMemoContent(String memoContent) {
		this.memoContent = memoContent;
	}
	
	
	
	
	
}
