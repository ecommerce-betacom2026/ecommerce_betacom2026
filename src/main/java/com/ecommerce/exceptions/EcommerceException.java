package com.ecommerce.exceptions;

public class EcommerceException extends RuntimeException{

	public EcommerceException() {}
	
	public EcommerceException(String msg) {
		super(msg); 
	}
	
}
