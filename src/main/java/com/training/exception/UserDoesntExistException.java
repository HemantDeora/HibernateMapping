package com.training.exception;

public class UserDoesntExistException extends Exception {
	
 static final long serialVersionUID = 1L;
	private String message;
	
	public UserDoesntExistException() {
		this.message = "User doesn't exist with the given email id";
	}

	public UserDoesntExistException(String message) {
		super(message);
		this.message = message;
	}
	
	@Override
	public String toString() {
		return "UserDoesntExistException [message=" + message + "]";
	}

}
