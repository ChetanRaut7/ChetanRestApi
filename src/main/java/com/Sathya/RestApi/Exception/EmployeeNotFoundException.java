package com.Sathya.RestApi.Exception;

@SuppressWarnings("serial")


public class EmployeeNotFoundException extends RuntimeException {
	

	public EmployeeNotFoundException(String message) {
	
	super(message);

}
}
