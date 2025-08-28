package com.test.code;

import java.math.BigDecimal;

public class TestBIgInteger {

    public static void main(String[] args) {
       /* BigDecimal result1 = new BigDecimal("200.00");
        BigDecimal result = BigDecimal.ZERO;
        result = result.add(result1);
        System.out.println(result);
*/
        /*int result = Integer.parseInt("00000000000000000000000000000000000000000000000001");
        System.out.println(result);*/

        System.out.println(formatString("SS_12_13"));
    }

    public static String formatString(String customerId) {
        // Format the number to be 3 characters wide, adding spaces as needed
        return String.format("%-12s", customerId);
    }
}
