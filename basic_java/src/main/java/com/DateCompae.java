package com;

import java.util.Calendar;
import java.util.Date;

public class DateCompae {

    public static void main(String[] args) {

        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(System.currentTimeMillis()));
        calendar.add(Calendar.HOUR_OF_DAY, (-1) * 5);
        Date customizedDate =  calendar.getTime();
        Date date = new Date();
        if(date.compareTo(customizedDate) > 0){
            System.out.println("greater then 0");
        }else {
            System.out.println("less");
        }

    }
}
