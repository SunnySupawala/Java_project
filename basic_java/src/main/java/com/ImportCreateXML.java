package com;

import com.crif.query.CreateXML;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ImportCreateXML {

    public static void main(String[] args) {
        String fileName = "example.txt";

        // Specify the path where you want to create the file
        for (int i = 1; i <= 500; i ++){
            String filePath = "D:\\dir\\import_file\\document_"+i+".doc";

            StringBuilder fileContent = new StringBuilder();

            fileContent.append("document_").append(i).append(".doc");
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
        }



        // Create a File object with the specified path



    }
}
