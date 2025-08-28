import java.util.HashMap;
import java.util.Map;

// Roman to int
public class RomanToInt {


    public static void main(String[] args) {

        Map<Character, Integer> map = new HashMap<Character, Integer>() {{
            put('I', 1);
            put('V', 5);
            put('X', 10);
            put('L', 50);
            put('C', 100);
            put('D', 500);
            put('M', 1000);
        }};

        String n = "IV";
        int results = 0;
        for (int i = 0 ; i < n.length()  ; i ++){
            if(i < n.length() - 1 && map.get(n.charAt(i)) < map.get(n.charAt(i+1))){
                results -=map.get(n.charAt(i));
            }else{
                results += map.get(n.charAt(i));
            }
        }

        System.out.println("results ==> " + results);
        String s = "";
        int result = 0;

    }
}
