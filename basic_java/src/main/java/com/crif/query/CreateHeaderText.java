package com.crif.query;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateHeaderText {

    public static void main(String[] args) {
        String fileName = "example.txt";

        // Specify the path where you want to create the file

            String filePath = "D:\\dir\\import_file\\header.txt";

            StringBuilder fileContent = new StringBuilder();
        for (int i = 1; i <= 500; i ++){
            fileContent.append(CreateXML.txtline1).append(i).append(CreateXML.txtLine2)
                    .append(i).append(CreateXML.txtLine3).append("\n");
        }
            File file = new File(filePath);
            try {
                // Check if the parent directory exists, and if not, create it

                // Create a BufferedWriter to write to the file
                BufferedWriter writer = new BufferedWriter(new FileWriter(filePath));

                // Write the content to the file
                writer.write(fileContent.toString());

                // Close the writer to save and release resources
                writer.close();

                System.out.println("Text file created at: " + filePath);
            } catch (IOException e) {
                System.err.println("An error occurred: " + e.getMessage());
            }




        // Create a File object with the specified path



    }
}
