package com.office.ex.memNote;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao { //메모 작성/저장, 조회, 수정, 삭제
	
	
	// 회원 ID가 문자열이므로 Key의 자료형을 String으로 설정.
	// 회원별로 여러 메모를 저장하기 위해 Value를 ArrayList로 설정.
	
	HashMap<String, ArrayList<MemoDto>> memos = new HashMap<>();
	
	
	
	
	/**
	 * [메모 작성]
	 * 역할 : 특정 회원의 메모 목록에 새로운 메모 저장
	 * 입력 : 회원 ID, 새로운 메모 정보가 담긴 MemoDto
	 * 처리 : 회원의 메모 목록이 없다면 새로 생성하고,
	 *       해당 회원의 메모 목록에 새로운 메모 객체 추가
	 * 출력 : 작성 성공(1)
	 */
	
	public int insertNewMemo(String memId, MemoDto memoDto) {
		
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
	
	
	/**
	 * [메모 수정]
	 * 역할 : 특정 회원의 메모 내용 수정
	 * 입력 : 회원 ID, 수정할 메모 번호와 내용이 담긴 MemoDto
	 * 처리 : 회원의 메모 목록을 가져와 번호가 일치하는 메모의 내용 변경
	 * 출력 : 수정 성공(1), 수정 실패(0)
	 */
	
	public int updateMemos(MemoDto memoDto) {
		
		if (!memos.containskey(memId)) {  // 만약 ID가 일치하지 않으면 0을 반환
			return 0;
		}
		
		ArrayList<MemoDto> savedMemos = memos.get(memId); // 저장된 밸류를 savedMemos에 저장
		
		for (int i = 0; i < savedMemos.size(); i++) { // 인덱스 작업을 실시하면
			
			MemoDto savedMemo = savedMemos.get(i);
			
			if (memoDto.getMemoNum() == savedMemo.getMemoNum()) {
				
				savedMemo.setMemoContent(memoDto.getMemoContent());
				
				return 1;
				
			}
			
		}
		
		return 0; //for문이 찾은거니까 바깥 쪽에 배치
		
	}


	public int deleteMemo(MemoDto memoDto) {
		
			if (!memos.containsKey(memoDto)) {
				return 0;
			}
			
			ArrayList<MemoDto> savedMemos = memos.get(memId);
			
			for (int i = 0; i < savedMemos.size(); i++) {
				
				MemoDto savedMemo = savedMemos.get(i);
			
			if (memoDto.getMemoNum() == savedMemo.getMemoNum()) {
				
				memoDto.setMemoContent(null);
				
				return 1;
				
			}
			
		}
		
		return 0;
			
		}
	
	
}











