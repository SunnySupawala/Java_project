/*
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.client.RestTemplate;

public class ResTemplateTest {

    public static void main(String[] args) {

        String url = "http://212.7.78.192:8080/cff-brk-clever-message-publisher/publish";
        String token = "Bearer eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJBZG1pbmlzdHJhdG9yRW5nIiwiZXhwIjoxNjY0MzU4NjM1LCJzZXNzaW9uSWQiOiI5ZTMyZGRmMC0zZjBhLTExZWQtYjVlYS0wMjQyYWNlNzAwMDYiLCJ1c2VySWQiOiI5NmFiNjA5MC0xYWEyLTExZWItYTZjNC0wMjQyYWNlNzAwMDIiLCJ1c2VybmFtZSI6IkFkbWluaXN0cmF0b3JFbmciLCJzb3VyY2UiOiJicm93c2VyIiwibWV0aG9kIjoiUE9TVCIsInJlcXVlc3RVUkwiOiJodHRwOi8vMTcyLjIzMS4wLjY6ODA4MC9sb2dpbiIsIm9ydUF1dGhvcml0aWVzIjpbIk9SVV9BRE1JTiIsIk9SVV9BRE1JTl9FWFRBVFRSUyIsIk9SVV9BRE1JTl9PUkdTIiwiT1JVX0FETUlOX1JPTEVTIiwiT1JVX0FETUlOX1VTRVJTIiwiT1JVX1VTRVIiXX0.3_PWeQflJcqlLpwrjLgR2ovUznFKLK9Whn7jNLFDVgQjguDp0zBCEy2Ibj3z3pXN3kcO-cS0oZw42aEnNa7Jfw";
        String jsonData = "{\n" +
                "  \"messageInfo\" : {\n" +
                "    \"singleActionMessage\" : {\n" +
                "      \"creditProductSA\" : [ {\n" +
                "        \"error\" : [ ],\n" +
                "        \"creditProductId\" : null,\n" +
                "        \"contractId\" : \"AC_20210428_C110_P1\",\n" +
                "        \"cbProductType\" : \"_03\",\n" +
                "        \"cbPerformanceStatus\" : \"_04\",\n" +
                "        \"overallExposure\" : 950.00,\n" +
                "        \"customerName\" : null,\n" +
                "        \"customerSurname\" : null,\n" +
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
                "  \"customerId\" : \"3E9A1DC0-A836-11EB-AB06-1EA8176FB4A0\",\n" +
                "  \"customerIdExternal\" : \"AC_20210428_C110\",\n" +
                "  \"processEngineGuid\" : \"3EBE95B0-A836-11EB-AB06-1EA8176FB4A0\",\n" +
                "  \"creationDateTime\" : 1664343940486,\n" +
                "  \"workDateTime\" : null,\n" +
                "  \"endDateTime\" : null,\n" +
                "  \"retryNr\" : null,\n" +
                "  \"errorYN\" : null,\n" +
                "  \"postErrorYN\" : null,\n" +
                "  \"postErrorDescription\" : null,\n" +
                "  \"transactionId\" : 3,\n" +
                "  \"jmsMessageId\" : null,\n" +
                "  \"resultCode\" : null\n" +
                "}";
        RestTemplate restTemplate = new RestTemplate();
        HttpHeaders headers = new HttpHeaders();
        headers.set("Authorization", token);
        headers.set("Content-Type", MediaType.APPLICATION_JSON_VALUE);
        headers.set("Accept", MediaType.APPLICATION_JSON_VALUE);
        HttpEntity<String> requestEntity = new HttpEntity<String>(jsonData,headers);
        String response = restTemplate.postForObject(url, requestEntity, String.class);
        System.out.println(response);

    }
}
*/
