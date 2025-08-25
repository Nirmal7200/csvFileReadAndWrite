//package com.example.demo;
//
//import com.opencsv.CSVReader;
//import com.opencsv.CSVReaderBuilder;
//import com.opencsv.exceptions.CsvValidationException;
//
//import java.io.FileReader;
//import java.io.IOException;
//
//@org.springframework.context.annotation.Configuration
//public class Configuration {
//
//
//
//    public Configuration() throws IOException, CsvValidationException {
//
//        CSVReader reader = new CSVReaderBuilder(new FileReader("C:\\Users\\nirma\\OneDrive\\Desktop\\readcsv\\people-10000.csv")).build();
//        String [] nextLine;
//        while ((nextLine = reader.readNext()) != null) {
//            // nextLine[] is an array of values from the line
//            System.out.println(nextLine[0] + nextLine[1] + "etc...");
//        }
//
//
//    }
//}
