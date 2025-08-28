package com.design.scenario;

public class ExternalCallHandler implements RequestHandler{
    @Override
    public void handle(Request request, Response response) {
        if(request.getIsCredit()){
            // call credit score services
        }

    }
}
