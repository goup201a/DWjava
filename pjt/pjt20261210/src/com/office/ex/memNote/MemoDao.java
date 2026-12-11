package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao {

	
	// 참조할 타입으로 아예 key는 문자열(메모 제목)과 (메모내용 뭐 그런거)ArrayList를 씀
	HashMap<String, ArrayList<MemoDto>> memos = new HashMap<>();
	
	public int insertNewMemo(String memId, MemoDto memoDto) {
	
}
