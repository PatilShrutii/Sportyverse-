package com.sportyverse.custom_exception;

public class ResourceAlreadyExistsException extends RuntimeException {
	public ResourceAlreadyExistsException(String mesg) {
		super(mesg) ;
	}

}
