package com.crif.query;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class QueryDynamicUtil {

    public List<QueryValues> mapOfDynamicQuery(){
        List<QueryValues> queryValuesMap = new ArrayList<>();
        queryValuesMap.add(new QueryValues("A4","Rintraccio anagrafico ML","it","153"));
        queryValuesMap.add( new QueryValues("A2","1°diffida inviata ML","en","151"));
        queryValuesMap.add( new QueryValues("A1","rintraccio telefonico ML","pl","150"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","zh","1"));
        queryValuesMap.add( new QueryValues("A5","Deposito decreto ingiuntivo ML","ka","45"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","ka","202"));
        queryValuesMap.add( new QueryValues("A3","1°diffida recapitata action","en","152"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","it","202"));
        queryValuesMap.add( new QueryValues("A3","1°diffida recapitata action","it","152"));
        queryValuesMap.add( new QueryValues("T1","TB1-subaction(no final)","en","1"));
        queryValuesMap.add( new QueryValues("DD","test","pl","5"));
        queryValuesMap.add( new QueryValues("No","None","zh","1"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","zh","202"));
        queryValuesMap.add( new QueryValues("DD","test","zh","5"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","ru","202"));
        queryValuesMap.add( new QueryValues("DD","test","ru","5"));
        queryValuesMap.add( new QueryValues("A1","rintraccio telefonico ML","en","150"));
        queryValuesMap.add( new QueryValues("A5","Deposito decreto ingiuntivo ML","ro","45"));
        queryValuesMap.add( new QueryValues("T1","TB1-subaction(no final)","ka","1"));
        queryValuesMap.add( new QueryValues("No","Nessuno","it","1"));
        queryValuesMap.add( new QueryValues("A5","Deposito decreto ingiuntivo ML","pl","45"));
        queryValuesMap.add( new QueryValues("A4","Rintraccio anagrafico ML","pl","153"));
        queryValuesMap.add( new QueryValues("T1","TB1-subaction(no final)","pl","1"));
        queryValuesMap.add( new QueryValues("T1","TB1-subaction(no final)","it","1"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","pl","1"));
        queryValuesMap.add( new QueryValues("No","None","en","1"));
        queryValuesMap.add( new QueryValues("DD","test","ro","5"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","pl","202"));
        queryValuesMap.add( new QueryValues("A4","Rintraccio anagrafico ML","ka","153"));
        queryValuesMap.add( new QueryValues("A5","Deposito decreto ingiuntivo ML","it","45"));
        queryValuesMap.add( new QueryValues("No","None","pl","1"));
        queryValuesMap.add( new QueryValues("A3","1°diffida recapitata action","ka","152"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","it","1"));
        queryValuesMap.add( new QueryValues("A1","rintraccio telefonico ML","it","150"));
        queryValuesMap.add( new QueryValues("No","None","ru","1"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","en","202"));
        queryValuesMap.add( new QueryValues("DD","test","ka","5"));
        queryValuesMap.add( new QueryValues("A2","1°diffida inviata ML","ka","151"));
        queryValuesMap.add( new QueryValues("DD","test","en","5"));
        queryValuesMap.add( new QueryValues("A1","rintraccio telefonico ML","ka","150"));
        queryValuesMap.add( new QueryValues("A3","1°diffida recapitata action","pl","152"));
        queryValuesMap.add( new QueryValues("T1","TB1-subaction(no final)","ro","1"));
        queryValuesMap.add( new QueryValues("DR","1°diffida recapitata","ro","202"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","ro","1"));
        queryValuesMap.add( new QueryValues("A2","1°diffida inviata ML","pl","151"));
        queryValuesMap.add( new QueryValues("A2","1°diffida inviata ML","it","151"));
        queryValuesMap.add( new QueryValues("A4","Rintraccio anagrafico ML","en","153"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","ka","1"));
        queryValuesMap.add( new QueryValues("DD","test","it","5"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","ru","1"));
        queryValuesMap.add( new QueryValues("A5","Deposito decreto ingiuntivo ML","en","45"));
        queryValuesMap.add( new QueryValues("No","None","ka","1"));
        queryValuesMap.add( new QueryValues("A1","rintraccio telefonico ML","ro","150"));
        queryValuesMap.add( new QueryValues("No","None","ro","1"));
        queryValuesMap.add( new QueryValues("DI","1 diffida inviata","en","1"));
        return queryValuesMap;

    }

    public static List<String> getListOfCode(){
        List<String> listOfCode = new ArrayList<>();
        listOfCode.add("CAS001_OruWebServiceUrl");
        listOfCode.add("CAS003_LogoutUrls");
        listOfCode.add("CAS004_PostLogoutRedirectUrl");
        listOfCode.add("CAS005_LoginUrl");
        listOfCode.add("CAS007_CasValidateUrl");
        listOfCode.add("CAS008_CasServiceUrl");
        listOfCode.add("CAS016_CasLogoutUrl");
        listOfCode.add("CL163_CleverEmailLinkBasePath");
        listOfCode.add("CL247_CLeverBatchSchedulerUrl");
        listOfCode.add("CL293_AllowedUrlList");
        listOfCode.add("CL318_FileDownloadApplicationUrl");
        listOfCode.add("DS014_UrlApplication");
        listOfCode.add("GE002_DocShareUrl");
        listOfCode.add("GE003_DocshareDocumentListUrl");
        listOfCode.add("GE004_DocshareWebServicesUrl");
        listOfCode.add("GE006_CleverUserListUrl");
        listOfCode.add("GE007_DocShareDownloadTrustedTokenUrl");
        return listOfCode;

    }

}
