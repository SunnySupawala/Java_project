package com.design.scenario;

public class CalculationHandler implements RequestHandler{
    @Override
    public void handle(Request request, Response response) {
        if(request.getAccountType().equalsIgnoreCase("SAVING")){
            request.setSavingAmount(request.getSavingAmount() * 3.5 );
        }
        if(request.getAccountType().equalsIgnoreCase("CREDIT")){
            request.setSavingAmount(request.getSavingAmount() * 7.8);
        }
        System.out.println("Calculation completed");
    }
}
