package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;
import com.office.ex.member.MemberDao;
import com.office.ex.member.MemberService;
import com.office.ex.memo.MemoController;
import com.office.ex.memo.MemoDao;
import com.office.ex.memo.MemoService;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		CurrentSignInedID currentSignInedID = 
				new CurrentSignInedID();
		
		MemberDao memberDao = new MemberDao();
		
		MemberController memberController = 
				new MemberController(
						scanner, 
						new MemberService(memberDao),
						currentSignInedID);
		
		// Set Dumy Data
		DumyData dumyData = new DumyData();
		dumyData.injectDumyData(memberDao);
		
		MemoController memoController = 
				new MemoController(
						scanner, 
						new MemoService(new MemoDao()), 
						currentSignInedID);
		
		
		while (systemFlag) {
			
			if (currentSignInedID.getSignInedMemberId() == null) {
				System.out.println("1.Member    99.Shutdown");
				
			} else {
				System.out.println("1.Member    2.Memo    99.Shutdown");
				
			}
			
			int selectedMenuNum = scanner.nextInt();
			
			switch (selectedMenuNum) {
			case 1:			// member service
				
				memberController.execute();
				
				break;

			case 2:			// memo service
				
				memoController.execute();
				
				break;
				
			case 99:		// shutdown
				systemFlag = false;
				System.out.println("Good bye~");
				break;
			}
			
		}
		
		scanner.close();
		
	}
	
}
