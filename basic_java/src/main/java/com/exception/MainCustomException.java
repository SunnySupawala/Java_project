package com.exception;

import java.util.Collections;
import java.util.List;

public class MainCustomException {

    public static void main(String[] args)  {
        List<String> list = Collections.EMPTY_LIST;
        if(list.isEmpty()){
            throw new ResourceNotFoundException("error Msg");
        }

    }
}
