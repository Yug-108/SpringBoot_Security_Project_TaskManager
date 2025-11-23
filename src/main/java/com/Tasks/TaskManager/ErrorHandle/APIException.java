package com.Tasks.TaskManager.ErrorHandle;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)
public class APIException extends RuntimeException{
	
	public APIException(String msg) {
		super(msg);
	}

}
