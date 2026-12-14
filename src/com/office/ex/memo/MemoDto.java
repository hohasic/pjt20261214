package com.office.ex.memo;

public class MemoDto {

	private String memo;
	private String memId;
	
	public MemoDto() {
		
	}
	
	public MemoDto(String memo, String memId) {
		super();
		this.memo = memo;
		this.memId = memId;
	}

	public String getMemo() {
		return memo;
	}

	public void setMemo(String memo) {
		this.memo = memo;
	}

	public String getMemId() {
		return memId;
	}

	public void setMemId(String memId) {
		this.memId = memId;
	}
	
}
