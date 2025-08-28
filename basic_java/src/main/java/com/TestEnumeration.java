package com;

public enum TestEnumeration {

    INQUIRY_CODE_STD_SO("TEXT", 15, 0, false, null, "Identificativo richiesta",
            "This field should be filled with the same value for all the records pertaining to the same inquiry, i.e. for all the single occurrence and multi occurrence records referred to the same collection treatment cycle / customer");


    private String fieldType;

    private int totalLenght;

    private int decimalLenght;

    private boolean sign;

    private String defaultValue;

    private String description;

    private String soruce;

    private TestEnumeration(String fieldType, int totalLenght, int decimalLenght, boolean sign, String defaultValue, String description, String soruce) {
        this.fieldType = fieldType;
        this.totalLenght = totalLenght;
        this.decimalLenght = decimalLenght;
        this.sign = sign;
        this.defaultValue = defaultValue;
        this.description = description;
        this.soruce = soruce;
    }

    public String getFieldType() {
        return fieldType;
    }

    public int getTotalLenght() {
        return totalLenght;
    }

    public int getDecimalLenght() {
        return decimalLenght;
    }

    public boolean isSign() {
        return sign;
    }

    public String getDefaultValue() {
        return defaultValue;
    }

    public String getDescription() {
        return description;
    }

    public String getSoruce() {
        return soruce;
    }



}
