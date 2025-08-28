package com.design.scenario;

public class FinalResponseHandler implements RequestHandler{
    @Override
    public void handle(Request request, Response response) {
        response.setStatus("SUCCESS");
        if ("SAVING".equals(request.getAccountType())) {
            response.setMessage("Savings calculation completed.");
            response.setFinalValue(request.getSavingAmount());
        } else if ("CREDIT".equals(request.getAccountType())) {
            response.setMessage("Credit score calculation completed.");
        }
        System.out.println("Final response constructed.");
    }
}
