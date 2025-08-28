import java.util.ArrayList;
import java.util.List;

public class FunctionScriptBuild {

    public static void main(String[] args) {
        List<String> strFunction = getFuntionName();
        List<String> strTable = getStrTable();

        strTable.forEach(s -> {
            System.out.println("IF EXISTS (SELECT * FROM sys.tables WHERE object_id = OBJECT_ID(N'dbo."+s+"'))");
            System.out.println("   DROP TABLE dbo."+s+";");
            System.out.println("");
        });
    }

    private static List<String> getStrTable() {
        List<String> strTableName = new ArrayList<>();
        strTableName.add("ACTIVITYCACHE");
        strTableName.add("ACTIVITYENGINE");
        strTableName.add("ACTIVITYENGINELOG");
        strTableName.add("ACTIVITYENGINELOGTRACE");
        strTableName.add("ACTIVITYENGINETRACE");
        strTableName.add("ACTIVITYFORMCACHE");
        strTableName.add("ACTIVITYFORMLOCALIZEDCACHE");
        strTableName.add("ACTIVITYTIMEOUT");
        strTableName.add("AUDITFIELDCACHE");
        strTableName.add("AUDITFIELDCACHERES");
        strTableName.add("AUDITRECORDCACHE");
        strTableName.add("CFTOOLSCONFIG");
        strTableName.add("CODEBOOKCACHE");
        strTableName.add("CONTENT_STORE");
        strTableName.add("DATAATTACHMENT");
        strTableName.add("DATADOCUMENTPRIVATEXML");
        strTableName.add("DATADOCUMENTXML");
        strTableName.add("DATADOCUMENTXMLDRAFT");
        strTableName.add("DATADOCUMENTXMLDRAFTENCRYPTED");
        strTableName.add("DATADOCUMENTXMLENCRYPTED");
        strTableName.add("DATADOCUMENTXSD");
        strTableName.add("DATADOCUMENTXSLT");
        strTableName.add("DATASEARCHFIELDCACHE");
        strTableName.add("DATASEARCHFIELDCACHERES");
        strTableName.add("DICTIONARYENTRY");
        strTableName.add("DICTIONARYENTRYLOCALIZATION");
        strTableName.add("EXCLUSION");
        strTableName.add("LOGCONFIGURATOR");
        strTableName.add("MODESHAPE_REPOSITORY");
        strTableName.add("NOTIFICATION");
        strTableName.add("PHASECACHE");
        strTableName.add("PRINTABLEDOCUMENT");
        strTableName.add("PROCEDURECACHE");
        strTableName.add("PROCEDUREENGINE");
        strTableName.add("PROCEDURESTACK");
        strTableName.add("PROCESSCACHE");
        strTableName.add("PROCESSCACHEREDEPLOYED");
        strTableName.add("PROCESSECMLINKS");
        strTableName.add("PROCESSENGINE");
        strTableName.add("PROCESSENGINESWITCHED");
        strTableName.add("PROCESSEXCLUSION");
        strTableName.add("PROCESSLOGTRACE");
        strTableName.add("PROCESSREDEPLOYEDTRACE");
        strTableName.add("PROCESSROLEWORKLIST");
        strTableName.add("PROCESSSESSION");
        strTableName.add("PROCESSSTATUSCACHE");
        strTableName.add("PROCESSSTATUSLOCALIZEDCACHE");
        strTableName.add("PROCESSUSERWORKLIST");
        strTableName.add("ROLEWORKLIST");
        strTableName.add("RUNNINGACTIVITY");
        strTableName.add("SEARCHDATA");
        strTableName.add("USERWORKLIST");
        strTableName.add("WORKLISTHISTORY");
        strTableName.add("WORKLISTHISTORYEXCLUSION");
        strTableName.add("WORKLISTHISTORYROLE");
        strTableName.add("WORKLISTHISTORYSNAPSHOT");
        strTableName.add("WORKLISTHISTORYUSER");
        return strTableName;

    }

    private static List<String> getFuntionName() {
        List<String> strFunctionName = new ArrayList<>();

        strFunctionName.add("ConvertUnixTimestampToDatetimeWithTimeZone");
        strFunctionName.add("DecryptLob");
        strFunctionName.add("EncryptLob");
        strFunctionName.add("fnAAGuidList");
        strFunctionName.add("fnActivityLatestVersion");
        strFunctionName.add("fnGetLocalization2");
        strFunctionName.add("fnGetLocalization4");
        strFunctionName.add("fnGetLocalizationArchive");
        strFunctionName.add("fnGetLockStatus");
        strFunctionName.add("fnIDSplit");
        strFunctionName.add("fnisinageinterval");
        strFunctionName.add("fnisinpendinginterval");
        strFunctionName.add("fnIsLocked");
        strFunctionName.add("fnLatestPhaseName");
        strFunctionName.add("fnLatestPhaseName2");
        strFunctionName.add("fnLatestProcessName");
        strFunctionName.add("fnLatestVersionGuid");
        strFunctionName.add("GetProcessWorklist");
        strFunctionName.add("GetRoleWorklists");
        strFunctionName.add("GetUserWorklists");
        strFunctionName.add("GetWorklist");
        strFunctionName.add("GetWorklistLocked");
        strFunctionName.add("GetWorklistUnlocked");

        return strFunctionName;

    }

}
