public class CountSumOfDigits {

    public static void main(String[] args) {
        int number = 1234567;
        int sum = 0;
        while (number != 0){
            sum = sum + number%10; // fetch last number
            number = number/10; // remove last number
        }
        System.out.println("Sum of digit :: " + sum);
    }

}
