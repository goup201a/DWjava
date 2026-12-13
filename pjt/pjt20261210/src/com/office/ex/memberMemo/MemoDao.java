package com.office.ex.memberMemo;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao { 

	HashMap<String, ArrayList<MemoDto>> memos = new HashMap<>();

	public int insertNewMemo(String memId, MemoDto memoDto) {

		if(!memos.containsKey(memId)) {
			
			memos.put(memId, new ArrayList<MemoDto>());
			
		}

		ArrayList<MemoDto> savedMemos = memos.get(memId); 

		savedMemos.add(memoDto);

	    return 1;
		
	}
		
	public ArrayList<MemoDto> searchMemos(String memId) { 
	
		ArrayList<MemoDto> savedMemos = memos.get(memId);
		
		return savedMemos;
		
	}

	public int updateMemo(String memId, MemoDto memoDto) {
		
		if (!memos.containsKey(memId)) {  
			return 0;
		}
		
		ArrayList<MemoDto> savedMemos = memos.get(memId); 
		
		for (int i = 0; i < savedMemos.size(); i++) { 
			
			MemoDto savedMemo = savedMemos.get(i);
			
			if (memoDto.getMemoNum() == savedMemo.getMemoNum()) {
				
				savedMemo.setMemoContent(memoDto.getMemoContent());
				
				return 1;
				
			}
			
		}
		
		return 0; 
		
	}

	public int deleteMemo(String memId, MemoDto memoDto) {
		
			if (!memos.containsKey(memId)) {
				return 0;
			}
			
			ArrayList<MemoDto> savedMemos = memos.get(memId);
			
			for (int i = 0; i < savedMemos.size(); i++) {
				
				MemoDto savedMemo = savedMemos.get(i);
			
			if (memoDto.getMemoNum() == savedMemo.getMemoNum()) {
				
				savedMemos.remove(savedMemo);
				
				return 1;
				
			}
			
		}
		
		return 0;
			
		}

}
