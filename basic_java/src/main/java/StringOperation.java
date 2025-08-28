import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

public class StringOperation {

    public static void main(String[] args) {
        List<String> strList = new ArrayList<>();
        strList.add("Sunny");
        strList.add("Jainesh");

        String[] str = strList != null ? strList.toArray(new String[0]) : null;
        for (String stri : strList){
            System.out.println(stri);
        }

        String result = checkException();
        System.out.println("result :: "+ result);

        String test = "test ";
        test = "test1";
        System.out.println(test);


    }

    private static String checkException() {
        String result = "";
        try{
            throw new RuntimeException();
        }catch (Exception ex){
            return  "Catch return ";
        }finally {
            return "Finally return";
        }
    }

}
