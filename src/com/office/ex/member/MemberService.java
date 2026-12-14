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

	public void signin(MemberDto memberDto) {
		
		MemberDto selectedMemberDto =
				memberDao.selectMemberByMemId(memberDto.getMemId());
		
		if (selectedMemberDto != null) {
			if (selectedMemberDto.getMemPw().equals(memberDto.getMemPw())) {
				System.out.println("MEMBER SIGNIN SUCCESS!!");
				
			} else {
				System.out.println("MEMBER SIGNIN FAIL!!");
			}
			
		} else {
			System.out.println("MEMBER SIGNIN FAIL!!");
			
		}
		
		
	}

}





