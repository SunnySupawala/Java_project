

public class EnumerationTest {

    public static void main(String[] args) {

        //System.out.println(StringUtils.startsWithIgnoreCase(Type.SEND_TO_AUTOMATIC_TREATMENT.name(), MovementType.SEND_TO.name()));

        Boolean isValid = org.apache.commons.lang.StringUtils.startsWith(Type.SEND_TO_AUTOMATIC_TREATMENT.name(), MovementType.SEND_TO.name());
        System.out.println(isValid);

    }


}
