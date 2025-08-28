package com.crif.query;

import java.util.*;

public class BuildQuery {
    String TYPE = "CL253_PartialPhase";

    public static void main(String[] args) {
        QueryDynamicUtil queryDynamicUtil = new QueryDynamicUtil();
        List<QueryValues> ListOfDynamicQuery = queryDynamicUtil.mapOfDynamicQuery();
        ListOfDynamicQuery.stream().forEach(s -> {
            System.out.println("IF NOT EXISTS (SELECT * FROM FRMK_ATTRIBUTE WHERE TYPE = 'CL253_PartialPhase' AND CODE = '"+ s.getCode()+"' AND ORGANIZATION = 'DEFAULT' AND LANGUAGE = '"+s.getLanguage()+"')");
            System.out.println("BEGIN");
            System.out.println("\tINSERT [dbo].[FRMK_ATTRIBUTE] ([id], [type], [code], [organization], [language], [ordinamento], [description], [attribute1], [attribute2], [attribute3], [attribute4], [attribute5], [attribute6], [attribute7], [attribute8], [attribute9], [attribute10], [activeFlag], [activeFlagWK], [deleteDate], [deleteUser], [updateDate]) ");
            System.out.println("\tVALUES (newid(), N'CL253_PartialPhase', N'"+s.getCode()+"', N'DEFAULT', N'"+s.getLanguage()+"', N'"+s.getOrdinaMento()+"', N'"+s.getDescription()+"', NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, NULL, 1, 1, NULL, NULL, GETDATE())");
            System.out.println("END");
            System.out.println("GO");
            System.out.println("");
        });


    }

}
