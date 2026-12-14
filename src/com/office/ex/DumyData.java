package com.office.ex;

import com.office.ex.member.MemberDao;
import com.office.ex.member.MemberDto;

public class DumyData {

	private String[] memIds = {"gildong", "chanho"};
	private String[] memPws = {"1234", "0000"};
	private String[] memMails = {"gildong@gmail.com", "chanho@naver.com"};
	private String[] memPhones = {"010-1234-5678", "010-9012-3456"};
	
	public void injectDumyData(MemberDao memberDao) {
		
		for (int i = 0; i < memIds.length; i++) {
			memberDao.insertNewMember(new MemberDto(memIds[i], memPws[i], memMails[i], memPhones[i]));
			
		}
		
		
		
	}
	
}
