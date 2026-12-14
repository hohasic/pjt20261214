package com.office.ex.member;

public class MemberService {

	private MemberDao memberDao;
	
	public MemberService(MemberDao memberDao) {
		this.memberDao = memberDao;
	}
	
	public void signup(MemberDto memberDto) {
		
		int result = memberDao.insertNewMember(memberDto);
		
		if (result > 0) {
			System.out.println("MEMBER SIGNUP SUCCESS!!");
			
		} else {
			System.out.println("MEMBER SIGNUP FAIL!!");
			
		}
		
	}

}
