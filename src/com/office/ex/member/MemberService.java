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

	public String signin(MemberDto memberDto) {
		
		MemberDto selectedMemberDto =
				memberDao.selectMemberByMemId(memberDto.getMemId());
		
		if (selectedMemberDto != null) {
			if (selectedMemberDto.getMemPw().equals(memberDto.getMemPw())) {
				System.out.println("MEMBER SIGNIN SUCCESS!!");
				
				return selectedMemberDto.getMemId();
				
			} else {
				System.out.println("MEMBER SIGNIN FAIL!!");
				
				return null;
				
			}
			
		} else {
			System.out.println("MEMBER SIGNIN FAIL!!");
			
			return null;
			
		}
		
		
	}

}





