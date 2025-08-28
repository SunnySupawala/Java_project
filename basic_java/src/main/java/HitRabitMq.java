import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class HitRabitMq {

    public static void main(String[] args) {
        String url = "http://212.7.78.192:8080/cff-brk-clever-message-publisher/publish";
        String jsonData = "{\n" +
                "  \"messageInfo\" : {\n" +
                "    \"singleActionMessage\" : {\n" +
                "      \"creditProductSA\" : [ {\n" +
                "        \"error\" : [ ],\n" +
                "        \"creditProductId\" : null,\n" +
                "        \"contractId\" : \"EB_11042022_C2_p1\",\n" +
                "        \"cbProductType\" : \"_09\",\n" +
                "        \"cbPerformanceStatus\" : \"_04\",\n" +
                "        \"overallExposure\" : 200.00,\n" +
                "        \"customerName\" : \"CO\",\n" +
                "        \"customerSurname\" : \"CTI\",\n" +
                "        \"zipCode\" : null,\n" +
                "        \"city\" : null,\n" +
                "        \"region\" : null,\n" +
                "        \"cbState\" : null,\n" +
                "        \"streetType\" : null,\n" +
                "        \"street\" : null,\n" +
                "        \"province\" : null,\n" +
                "        \"civicNumber\" : null,\n" +
                "        \"buildingNumber\" : null,\n" +
                "        \"entryNumber\" : null,\n" +
                "        \"appartment\" : null,\n" +
                "        \"floor\" : null,\n" +
                "        \"nrCA\" : 0,\n" +
                "        \"nrCO\" : 0,\n" +
                "        \"productStatus\" : 0,\n" +
                "        \"letterNumber\" : null,\n" +
                "        \"retryNum\" : 0\n" +
                "      } ]\n" +
                "    },\n" +
                "    \"receiptRegistrationMessage\" : null,\n" +
                "    \"updateClassificationMessage\" : null,\n" +
                "    \"dialIvrMessage\" : null,\n" +
                "    \"dialAutomaticMessage\" : null,\n" +
                "    \"dialDirectMessage\" : null,\n" +
                "    \"smsEmailMessage\" : null,\n" +
                "    \"dialResponseMessage\" : null,\n" +
                "    \"processTriggerMessage\" : null,\n" +
                "    \"priorityCalculationMessage\" : null,\n" +
                "    \"assignedCaseMessage\" : null\n" +
                "  },\n" +
                "  \"type\" : \"SINGLE_ACTION\",\n" +
                "  \"source\" : \"C_LEVER\",\n" +
                "  \"customerId\" : \"E1B11820-B973-11EC-B446-0242ACE7000F\",\n" +
                "  \"customerIdExternal\" : \"EB_11042022_C2\",\n" +
                "  \"processEngineGuid\" : \"E3FAE110-B973-11EC-B446-0242ACE7000F\",\n" +
                "  \"creationDateTime\" : 1664173603307,\n" +
                "  \"workDateTime\" : null,\n" +
                "  \"endDateTime\" : null,\n" +
                "  \"retryNr\" : null,\n" +
                "  \"errorYN\" : null,\n" +
                "  \"postErrorYN\" : null,\n" +
                "  \"postErrorDescription\" : null,\n" +
                "  \"transactionId\" : 3,\n" +
                "  \"jmsMessageId\" : null,\n" +
                "  \"resultCode\" : null\n" +
                "}\n";
        String token =  "";


        //sendMessageToPublisher()



    }


    public static void sendMessageToPublisher(String stringUrl, String jsonData, boolean isRetriable, String token) throws Exception{
        URL url;
        url = new URL(stringUrl);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setDoOutput(true);
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Accept", "application/json");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setRequestProperty("Authorization", token);

        OutputStream os = conn.getOutputStream();
        byte[] input = jsonData.getBytes("utf-8");
        os.write(input, 0, input.length);
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
        StringBuilder response = new StringBuilder();
        String responseLine = null;
        while ((responseLine = br.readLine()) != null) {
            response.append(responseLine.trim());
        }
        System.out.println("response of publisher " + response);
    }

}
