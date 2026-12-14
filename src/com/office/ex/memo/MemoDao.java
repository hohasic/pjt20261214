package com.office.ex.memo;

import java.util.ArrayList;
import java.util.HashMap;

public class MemoDao {
	
	HashMap<String, ArrayList<String>> memoDB = new HashMap<>();
	
	public int insertNewMemo(MemoDto memoDto) {
		
		ArrayList<String> memos = memoDB.get(memoDto.getMemId());  // null !null
		
		int myMemosSize1 = 0;
		
		if (memos == null) {
			memoDB.put(memoDto.getMemId(), new ArrayList<String>());
			myMemosSize1 = 0;
			
		} else {
			myMemosSize1 = memoDB.get(memoDto.getMemId()).size();
			
		}
		
		memos.add(memoDto.getMemo());
		
		int myMemosSize2 = memos.size();
		
		return myMemosSize2 > myMemosSize1 ? 1 : 0;
		
		
	}

}
