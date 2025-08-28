package com.design.scenario;

import lombok.Data;

@Data
public class Response {

    private Integer score;
    private String status;
    private String message;
    private Double finalValue;
}
