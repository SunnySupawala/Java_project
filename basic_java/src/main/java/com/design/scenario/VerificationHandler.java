package com.design.scenario;

public class VerificationHandler implements RequestHandler{

    @Override
    public void handle(Request request, Response response) {
            if(request.getAccountType().equalsIgnoreCase("SAVING")){
                request.setIsSaving(Boolean.TRUE);
                request.setIsCredit(Boolean.FALSE);
                request.setVerification(Boolean.TRUE);
            } else if (request.getAccountType().equalsIgnoreCase("CREDIT")) {
                request.setIsCredit(Boolean.TRUE);
                request.setVerification(Boolean.TRUE);
            }else {
                request.setVerification(Boolean.FALSE);
                response.setMessage("Acount type is not available");
                response.setStatus("Failed");
            }
    }
}
