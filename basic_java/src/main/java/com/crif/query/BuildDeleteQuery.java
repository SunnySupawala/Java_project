package com.crif.query;

import java.util.List;

public class BuildDeleteQuery {

    public static void main(String[] args) {

        String nextLine = "\n";

        List<String> listOfCode = QueryDynamicUtil.getListOfCode();
        listOfCode.forEach(s ->{
            StringBuilder sb = new StringBuilder();
            sb.append("IF EXISTS ( SELECT * FROM FRMK_CONFIG where code = '")
                            .append(s).append("')").append(nextLine).append("BEGIN").append(nextLine)
                            .append("\t")
                            .append("DELETE FROM FRMK_CONFIG WHERE CODE = '").append(s)
                            .append("')").append(nextLine).append("END").append(nextLine).append("GO").append(nextLine);
            System.out.println(sb.toString());
        });

    }
}
