package com.design.scenario;

import java.util.ArrayList;
import java.util.List;

public class HandlerChain {

    private final List<RequestHandler> handlers = new ArrayList<>();

    public void addHandler(RequestHandler handler){
        handlers.add(handler);
    }

    public void process(Request request, Response response) {
        for (RequestHandler handler : handlers) {
            handler.handle(request, response);
            if ("FAILED".equals(response.getStatus())) {
                break; // Stop chain if a handler marks the response as FAILED
            }
        }
    }

}
