package com.JsonMapper;

public class MainClass {
    public static void main(String[] args) {

        String jsonString = "{ \"name\": \"John Doe\", \"age\": 30 }";
        JsonObjectMapper jsonObjectMapper = new JsonObjectMapper();
        IUserVo userVO = jsonObjectMapper.execute(jsonString, IUserVo.class);
        System.out.println(userVO.getAge());
    }
}
