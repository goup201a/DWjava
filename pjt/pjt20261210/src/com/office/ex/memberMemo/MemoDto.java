package com.office.ex.memberMemo;

public class MemoDto {

	private int memoNum;        
	private String memoContent;

	public MemoDto() {
		
	}
	
	public MemoDto(int memoNum, String memoContent) {
		super();
		this.memoNum = memoNum;
		this.memoContent = memoContent;
	}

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
