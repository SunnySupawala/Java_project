public class CountEvenAndOddDigits {

    public static void main(String[] args) {
        int number = 123456;
        int even_count = 0;
        int odd_count= 0;
        int rem = 0 ;
        while(number != 0){
            rem = number % 10; // give last number
            if(rem % 2 == 0){
                even_count++;
            }else {
                odd_count++;
            }
            number = number/10; // remove last number
        }
        System.out.println("even_count :: " +even_count);
        System.out.println("odd_count :: " +odd_count);
    }

}
