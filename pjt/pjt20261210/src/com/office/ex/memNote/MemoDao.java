package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao { //메모 작성/저장, 조회, 수정, 삭제
	
	
	// 회원 ID가 문자열이므로 Key의 자료형을 String으로 설정.
	// 회원별로 여러 메모를 저장하기 위해 Value를 ArrayList로 설정.
	
	HashMap<String, ArrayList<MemoDto>> memos = new HashMap<>();
	
	public int insertNewMemo(String memId, MemoDto memoDto) { // 메모 작성 및 저장
		
		// 일단 key를 넣어 value를 꺼내야 됨. key가 맞으면? 새로 작성한 MemoDto를 저장시킴
		
		if(!memos.containsKey(memId)) {
			
			memos.put(memId, new ArrayList<MemoDto>());
			
		}
		
		// 해당 회원의 목록을 가져옴
		ArrayList<MemoDto> savedMemos = memos.get(memId); // key 입력해 접근 성공해서 value를 참조 변수에 담음
		
		// 메모 목록에 새로운 메모 추가 //value에 값을 담음
		savedMemos.add(memoDto);

	    // 저장 성공
	    return 1;
		
	}
		
	public ArrayList<MemoDto> searchMemos(String memId) { // 메모 조회
	
		ArrayList<MemoDto> savedMemos = memos.get(memId);
		
		return savedMemos;
		
	}
	
	
	public int updateMemos() {
		

	
	}


}