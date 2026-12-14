package com.office.ex.member;

import java.util.Scanner;

public class MemberController {

	private Scanner scanner;
	private MemberService memberService;
	
	public MemberController(Scanner scanner, MemberService memberService) {
		this.scanner = scanner;
		this.memberService = memberService;
	}
	
	public void execute() {
		
		boolean memberServiceFlag = true;
		
		while (memberServiceFlag) {
			
			System.out.println("1.signup    2.signin    3.signout    4.modify    5.delete    99.member-out");
			int selectedMenuNum = scanner.nextInt();
			
			String memId;
			String memPw;
			String memMail;
			String memPhone;
			
			MemberService memberService = 
					new MemberService(new MemberDao());
			
			switch (selectedMenuNum) {
			case 1:
				System.out.println("Input new member ID!!");
				memId = scanner.next();
				
				System.out.println("Input new member PW!!");
				memPw = scanner.next();
				
				System.out.println("Input new member MAIL!!");
				memMail = scanner.next();
				
				System.out.println("Input new member PHONE!!");
				memPhone = scanner.next();
				
				MemberDto memberDto = 
						new MemberDto(memId, memPw, memMail, memPhone);
				
				memberService.signup(memberDto);
				
				break;

			case 2:
				
				break;
				
			case 3:
				
				break;
				
			case 4:
				
				break;
				
			case 5:
				
				break;
				
			case 99:
				memberServiceFlag = false;
				System.out.println("Member Service Out!!");
				break;
			}
			
		}
		
	}
	
}
