import com.CustomerExtVO;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.*;

public class TestString {

    public static void main(String[] args) {
        String soaCode= "778";
        String fileName = "D:\\CRIF_WORKSPACE\\upload_file_geneate\\"+soaCode+"_Upload-file.txt";
        int sequentialNumber = 1;
        List<String> listOfString = CustomerExtVO.getListOfCustomer();
        String date = "21072025";

        try {
            File file = new File(fileName);

            // Check if the file already exists
            if (!file.exists()) {
                file.createNewFile(); // Create the file if it doesn't exist
            }
            FileWriter fileWriter = new FileWriter(file);
            BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);


            for (String customerExtId : listOfString) {
                //int result =  Integer.valueOf(customerExtId.split("B")[1]);
                String test = "CU"+formatString(customerExtId)+"                                                                            TB1"+formatSoaNumber(Integer.valueOf(soaCode))+date+"000000000000002    Y                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            "+formatNumberToSevenDigits(sequentialNumber)+"";
                bufferedWriter.write(test);
                sequentialNumber++;
                bufferedWriter.newLine();
                String anotherLine = "NO"+date+"                                    2050571016                          XXHera - Pagato Totale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                "+formatNumberToSevenDigits(sequentialNumber)+"";
                bufferedWriter.write(anotherLine);
                sequentialNumber++;
                bufferedWriter.newLine();

            }
            sequentialNumber++;
        String lastLine = "EF                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      "+formatNumberToSevenDigits(sequentialNumber);
            bufferedWriter.write(lastLine);
        }catch (IOException ex){
            System.err.println("An error occurred while creating the file: " + ex.getMessage());
        }



       /* for (String customerExtId : listOfString) {
            int result =  Integer.valueOf(customerExtId.split("A")[1]);
            String test = "CU"+customerExtId.split("A")[0]+"A"+formatNumber(result)+"                                                                                    125"+soaCode+" "+date+"000000000000002    Y                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            "+formatNumberToSevenDigits(sequentialNumber)+"";
            System.out.println(test);
            sequentialNumber++;
            String anotherLine = "NO"+date+"                                    2050571016                          XXHera - Negativo - Irreperibile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      "+formatNumberToSevenDigits(sequentialNumber)+"";
            System.out.println(anotherLine);
            sequentialNumber++;


        }*/

        /*for (int i = 0 ; i < 155 ; i ++){
            String test = "CUSS_12_11_2024_A"+formatNumber(sequenceCustomerNumber)+"                                                                                    1251027 17122024000000000000002    Y                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            "+formatNumberToSevenDigits(sequentialNumber)+"";
            sequenceCustomerNumber++;
            sequentialNumber++;
            System.out.println(test);
        }*/
    }

    public static String formatString(String customerId) {
        // Format the number to be 3 characters wide, adding spaces as needed
        return String.format("%-26s", customerId);
    }
    public static String formatNumber(int number) {
        // Format the number to be 3 characters wide, adding spaces as needed
        return String.format("%-3d", number);
    }

    public static String formatSoaNumber(int number) {
        // Format the number to be 3 characters wide, adding spaces as needed
        return String.format("%-5d", number);
    }

    public static String formatNumberToSevenDigits(int number) {
        // Format the number to be 7 digits wide, padding with leading zeros as needed
        return String.format("%07d", number);
    }


    public void m1(String m1){
        System.out.println("Print String");
    }

    public void m1(Object m1){
        System.out.println("Print Object");
    }

    public static String returnTest(){
        String result = "";
        try{
            System.out.println("try statement");
        }catch(Exception ex){
            result = "catch";
        }
        finally {
            result = "finally";
        }
        return result;
    }


}
