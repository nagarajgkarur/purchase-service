package com.stock.management.purchase_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

@ControllerAdvice
public class GlobalException {

	@ExceptionHandler(MandatoryParameterMissing.class)
	public ResponseEntity<ErrorResponseModel> mandatoryParameterMissingHandler(MandatoryParameterMissing ex,WebRequest wr){
		ErrorResponseModel errorResponseModel = new ErrorResponseModel(ex.getMessage(), ex.getData());
		errorResponseModel.setCode(HttpStatus.BAD_REQUEST.value());
		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponseModel);
	}
}
