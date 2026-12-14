package com.office.ex;

import java.util.Scanner;

import com.office.ex.member.MemberController;
import com.office.ex.member.MemberDao;
import com.office.ex.member.MemberService;

public class MainClass {

	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		boolean systemFlag = true;
		
		MemberController memberController = 
				new MemberController(scanner, new MemberService(new MemberDao()));
		
		while (systemFlag) {
			
			System.out.println("1.Member    2.Memo    99.Shutdown");
			int selectedMenuNum = scanner.nextInt();
			
			switch (selectedMenuNum) {
			case 1:			// member service
				
				memberController.execute();
				
				break;

			case 2:			// memo service
				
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
