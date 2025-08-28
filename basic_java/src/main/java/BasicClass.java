import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Optional;

public class BasicClass {
    public static void main(String[] args) {
        ResponseEntity<String> stringResponseEntity = new ResponseEntity<>(HttpStatus.PROCESSING);
        String body = stringResponseEntity.getBody();
        String jonNr = "123456";
        stringResponseEntity = new ResponseEntity<>("UPDATED",HttpStatus.ACCEPTED);
        Optional.of(stringResponseEntity.getBody()).ifPresent(s ->{
            if(s.equals("UPDATED")){
                System.out.println(jonNr);
            }else
                System.out.println("else condition");
        });
        System.out.println(body);
    }


    public static void someMethod(Object o) {
        System.out.println("Object method Invoked");
    }


    public static void someMethod(String s) {
        System.out.println("String method Invoked");
    }
}
