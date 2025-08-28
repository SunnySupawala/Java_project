package com.crif.xml;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class CreateImportFile {

    public static void main(String[] args) {
        //System.out.println(ImportXMLString.xml);
        String customerIdExternalBase = "SS_12_02_2025_A";


        int counter = 0;
        for (int i = 0; i < 5; i++) {
            String fileName = "D:\\CRIF_WORKSPACE\\Import\\CleverNext\\CLN-1082\\"+customerIdExternalBase+""+i+""+"_Upload.xml";
            try{
                File file = new File(fileName);
                if (!file.exists()) {
                    file.createNewFile(); // Create the file if it doesn't exist
                }
                String modifiedXml = ImportXMLString.xml.replaceAll("\\{counter\\}", String.valueOf(i));
                FileWriter fileWriter = new FileWriter(file);
                BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
                //System.out.println(modifiedXml);
                bufferedWriter.write(modifiedXml);
                bufferedWriter.flush();

            }catch (IOException ex){
                System.err.println("An error occurred while creating the file: " + ex.getMessage());
            }
        }
    }
}
