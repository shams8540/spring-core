package com.infosys.spring_boot_simple_crud_operation.exceptio;

public class IdNotFoundException extends Exception {

	private String msg;

	public IdNotFoundException(String msg) {
		super(msg);
		this.msg = msg;
	}

	public String getMsg() {
		return msg;
	}

	public void setMsg(String msg) {
		this.msg = msg;
	}
	
	
}
