package com.office.ex.member;

import java.util.Scanner;

import com.office.ex.CurrentSignInedID;

public class MemberController {

	private Scanner scanner;
	private MemberService memberService;
	private CurrentSignInedID currentSignInedID;
	
	public MemberController(
			Scanner scanner, 
			MemberService memberService, 
			CurrentSignInedID currentSignInedID) {
		this.scanner = scanner;
		this.memberService = memberService;
		this.currentSignInedID = currentSignInedID;
	}
	
	public void execute() {
		
		boolean memberServiceFlag = true;
		
		while (memberServiceFlag) {
			
			if (currentSignInedID.getSignInedMemberId() == null) {
				System.out.println("1.signup    2.signin    99.member-out");
				
			} else {
				System.out.println("3.signout    4.modify    5.delete    99.member-out");
				
			}

			int selectedMenuNum = scanner.nextInt();
			
			String memId;
			String memPw;
			String memMail;
			String memPhone;
			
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
				
				memberService.signup(new MemberDto(memId, memPw, memMail, memPhone));
				
				break;

			case 2:
				
				System.out.println("Input member ID!!");
				memId = scanner.next();
				
				System.out.println("Input member PW!!");
				memPw = scanner.next();
				
				String signInedMemberId = memberService.signin(new MemberDto(memId, memPw));
				
				currentSignInedID.setSignInedMemberId(signInedMemberId);
				
				break;
				
			case 3:
				
				currentSignInedID.setSignInedMemberId(null);
				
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
