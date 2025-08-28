import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;

public class StringArray {


        public static void main(String[] args) {

            Map<String, String> mapOfOrgsName = new HashMap<>();
            mapOfOrgsName.put("0001", "Demo 1");
            mapOfOrgsName.put("0001001", "Demo 2");
            mapOfOrgsName.put("000100101", "Demo 3");

            StringBuilder sb = new StringBuilder();
            //String temp = "/organization/0001";
            String temp1 = "/AdmOrganization/0001";
            String temp2 = "/AdmOrganization/0001/0001001";
            String temp3 = "/AdmOrganization/0001/0001001/000100101";

            String[] split1 = temp3.split("/");
            System.out.println(split1.length);
            System.out.println(Arrays.stream(split1).collect(Collectors.toList()));

            System.out.println(sb.toString());


            // /AdmOrganization/0001/0001002


        }

}
