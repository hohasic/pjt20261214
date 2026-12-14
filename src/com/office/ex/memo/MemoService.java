package com.office.ex.memo;

public class MemoService {

	private MemoDao memoDao;
	
	public MemoService(MemoDao memoDao) {
		this.memoDao = memoDao;
		
	}

	public void write(MemoDto memoDto) {
		int result = memoDao.insertNewMemo(memoDto);
		
		if (result > 0) {
			System.out.println("MEMO WRITE SUCCESS!!");
			
		} else {
			System.out.println("MEMO WRITE FAIL!!");
			
		}
		
	}

}
