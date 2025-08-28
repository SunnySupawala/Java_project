package com;

import org.apache.commons.lang.StringEscapeUtils;

import java.util.Scanner;

public class EscapeUtils {

    public static void main(String[] args) {
        Scanner scanner = new Scanner( System.in);
        String sc = scanner.nextLine();
        String line = StringEscapeUtils.escapeHtml(sc);
        System.out.println(line);

        StringBuilder sb = new StringBuilder("I am a good developer");

        if(0 ==1){
            System.out.println("Test");
        }else if(1==1){
            System.out.println("Test 2");
        }

    }
}
