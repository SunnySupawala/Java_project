import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class BigDecimalTest {

    public static void main(String[] args) {

    BigInteger NrDaysProcessing = BigInteger.ZERO;
    if(NrDaysProcessing.compareTo(BigInteger.ZERO) > 0){
        System.out.println("Print big value");
        System.out.println(NrDaysProcessing.compareTo(BigInteger.ZERO));
    }else {
        System.out.println("Print small value ");
        System.out.println(NrDaysProcessing.compareTo(BigInteger.ZERO));
        System.out.println("BigInteger Zero "+ BigInteger.ZERO);
        System.out.println("Decimal to Integer Zero "+ BigDecimal.ZERO.toBigInteger());

    }



    }
}
