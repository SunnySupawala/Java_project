package com.design.scenario;

import lombok.Data;

@Data
public class Request {

    private String accountType;
    private Double savingAmount;
    private Boolean verification;
    private String status;
    private Boolean isSaving;
    private Boolean isCredit;
    private String message;

}
