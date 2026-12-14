package com.office.ex.memo;

import java.util.Scanner;

import com.office.ex.CurrentSignInedID;

public class MemoController {

	private Scanner scanner;
	private MemoService memoService;
	private CurrentSignInedID currentSignInedID;
	
	public MemoController(
			Scanner scanner, 
			MemoService memoService, 
			CurrentSignInedID currentSignInedID) {
		
		this.scanner = scanner;
		this.memoService = memoService;
		this.currentSignInedID = currentSignInedID;
		
	}

	public void execute() {
		
		boolean memoServiceFlag = true;
		
		while (memoServiceFlag) {
			
			System.out.println("1.write    2.read    3.modify    4.delete    99.memo-out");
			
			int selectedMenuNum = scanner.nextInt();
			
			String memo;
			
			switch(selectedMenuNum) {
				case 1:			// 1. write
					
					System.out.println("Input new memo!!");
					memo = scanner.nextLine();
					
					memoService.write(new MemoDto(memo, currentSignInedID.getSignInedMemberId()));
					
					break;
					
				case 2:			// 2. read
					
					break;
					
				case 3:			// 3. modify
					
					break;
					
				case 4:			// 4. delete
					
					break;
					
				case 99:		// 99. memo-out
					
					break;
			}
			
		}
		
	}

}











