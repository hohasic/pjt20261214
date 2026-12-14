package com.office.ex.member;

import java.util.HashMap;

public class MemberDao {

	HashMap<String, MemberDto> memberDB = new HashMap<String, MemberDto>();
	
	public int insertNewMember(MemberDto memberDto) {
		
		memberDB.put(memberDto.getMemId(), memberDto);
		
		return memberDB.get(memberDto.getMemId()) != null ? 1 : 0;
		
	}

	public MemberDto selectMemberByMemId(String memId) {
		
		MemberDto memberDto = memberDB.get(memId);
		
		return memberDto;
		
	}

}
