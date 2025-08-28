package com;

import it.quix.lib.bigdecimal.text.BigDecimalFormat;
import org.apache.commons.lang.StringUtils;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.ParseException;
import java.util.Locale;
import java.util.function.Predicate;

public class TEs {

    public static void main(String[] args) {
        String result = getAttributeDecimal(new BigDecimal(0), 2);
        System.out.println(result);

    }

    private static String getAttributeDecimal(Object value, int decimal) {
        if(value == null ) {
            return " s=\"M\" />" ;
        }
        String pattern = "#0";
        if (decimal > 0) {
            pattern = pattern.concat(".");
            for(int i = 0; i<decimal; i++) {
                pattern = pattern.concat("0");
            }
        }
        BigDecimalFormat bdf = new BigDecimalFormat(pattern, Locale.ENGLISH);
        return " v=\"" + bdf.format((BigDecimal)value) + "\" />" ;
    }



}
