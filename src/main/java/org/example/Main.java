package org.example;

import org.example.csv.CsvParser;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Program started");

        CsvParser csvParser = new CsvParser(Path.of(args[0]), Integer.parseInt(args[1]));

        for (int i = 0; i < 200; i ++) {
            csvParser.nextValue();
            System.out.println(csvParser.getCurrentValue() + " " + csvParser.getCurrentLineId());
        }


    }
}