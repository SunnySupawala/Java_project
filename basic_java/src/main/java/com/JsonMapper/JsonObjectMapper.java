package com.JsonMapper;


import com.fasterxml.jackson.databind.ObjectMapper;

public class JsonObjectMapper {

    // Generic method to convert JSON string to an object of the given class type
    public <T> T fromJson(String jsonString, Class<T> type) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return objectMapper.readValue(jsonString, type);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Generic method to execute processing on a given JSON and class type
    public <T> T execute(String jsonString, Class<T> type) {
        return fromJson(jsonString, type);
    }
}
