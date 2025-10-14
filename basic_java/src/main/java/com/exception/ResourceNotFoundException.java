package com.exception;

public class ResourceNotFoundException extends RuntimeException{

    ResourceNotFoundException(String errorMsg){
        super(errorMsg);
    }

}
