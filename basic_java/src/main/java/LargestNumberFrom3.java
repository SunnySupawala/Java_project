public class LargestNumberFrom3 {

    public static void main(String[] args) {
        int a = 4 ;
        int b = 5;
        int c = 9;

        int largestNumber = c > (a>b? a: b) ? c : (a>b ? a: b);
        System.out.println(largestNumber);

        String t1 = "Administrator";
        String t2 = "AdministratorEng";
        System.out.println(t1.equalsIgnoreCase(t2));

    }

}
