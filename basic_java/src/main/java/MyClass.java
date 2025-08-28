import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MyClass {
    public static void main(String args[]) {
        String sentence = "time to write great code";
        String word = longestEvenLengthWord(sentence);
        System.out.println(word);

        List<Integer> emptyList = Arrays.asList();
        int maxOfEmpty = emptyList.stream()
                .reduce(Integer.MAX_VALUE, Integer::max);
        System.out.println("Maximum value of an empty list: " + maxOfEmpty); //output Integer.MIN_VALUE
    }
    
    public static String longestEvenLengthWord(String sentence) {
        String [] str = sentence.split(" ");
        Integer result = Arrays.stream(str).filter(s -> s.length() % 2 == 0).map(s -> s.length()).reduce(Integer.MIN_VALUE, Integer::max);
        System.out.println(result);
        return null;
    }



}