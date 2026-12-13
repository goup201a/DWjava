package com.office.ex.memberMemo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

public class MemberDao {

	HashMap<String, MemberDto> members = new HashMap<String, MemberDto>(); 

	public int insertNewMember(MemberDto memberDto) {

	   if (members.containsKey(memberDto.getMemId())) {
	       return 0;
	        }

	   members.put(memberDto.getMemId(), memberDto);

	       return 1;
	       
	    }

	public int searchMemberByMemIdAndMemPw(MemberDto memberDto) {
		
		if (!members.containsKey(memberDto.getMemId())) {
			return 0; 
		}
		
		MemberDto savedMember = members.get(memberDto.getMemId()); 

		if (memberDto.getMemPw().equals(savedMember.getMemPw())) { 
			return 1;
			
		}
		
		return 0;
		
	}

	public int updateMember(MemberDto memberDto) { 

	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }

	    members.put(memberDto.getMemId(), memberDto);

	    return 1;
	}

	public int deleteMember(MemberDto memberDto) { 

	    if (!members.containsKey(memberDto.getMemId())) {
	        return 0;
	    }
	    
	    members.remove(memberDto.getMemId()); 
	    
	    return 1;
	    
	}
	
}
