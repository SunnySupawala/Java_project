package com.design.scenario;

public class ChainingProcessMain {

    // to create chaining process
    //COR desing pattern (Chain of responsibilities)
    public static void main(String[] args) {

        Request request = new Request();
        request.setSavingAmount(100.00);
        request.setAccountType("SAVING");
        Response response = new Response();

        HandlerChain chain = new HandlerChain();
        chain.addHandler(new VerificationHandler());
        chain.addHandler(new CalculationHandler());
        chain.addHandler(new ExternalCallHandler());
        chain.addHandler(new FinalResponseHandler());

        chain.process(request, response);
        System.out.println(response);
    }
}
