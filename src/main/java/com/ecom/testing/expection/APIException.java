package com.ecom.testing.expection;

public class APIException extends RuntimeException {
    private static final long serialVersionUID = 1L;
    APIException(){

    }
    public APIException(String message){
        super(message);
    }

}
