import java.math.BigDecimal;
import java.util.*;

public class MapStringConcat {

    public static void main(String[] args) {
        List<String> listString = new ArrayList<>();
        listString.add("Test");
        listString.add("Test2");
        Map<String, Object> mapOfString = new HashMap<>();
        mapOfString.put("SIR", "Test is the sir");
        mapOfString.put("LIR", listString);
        mapOfString.put("Sunny", "Sunny Supawala");

        System.out.println(mapOfString);

        String s1 = (String) mapOfString.get("SIR");

        List<String> s2List = (List) mapOfString.get("LIR");

        System.out.println("s1 ==> "+ s1);

        System.out.println("s2 ==> "+ s2List);



        System.out.println(new Date());
    }
}
