public class PracticeBaseLogic {

    public static void main(String[] args) {
        String original_string = "ABCDEF";
        String rev = "";
        int length = original_string.length();
        char[] stringArray = original_string.toCharArray();

        for(int i = length-1 ; i >=0 ; i--){
            rev = rev + stringArray[i];
        }
        System.out.printf("reverse:: " +rev);

    }

}
