package org.example.csv;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class CsvParser {

    private final int searchColumnNumber;
    private final BufferedReader bufferedReader;
    private int currentLineNum = 0;
    private int currentLineId = 0;
    private int columnCount;
    private String currentValue;


    public CsvParser(Path pathToFile, int searchColumnNumber) throws IOException {
        this.searchColumnNumber = searchColumnNumber;
        this.bufferedReader = Files.newBufferedReader(pathToFile, StandardCharsets.UTF_8);
    }

    public int nextValue() throws IOException {

        String line;
        while ((line = bufferedReader.readLine()) != null) {
            currentLineNum++;
            if (line.isBlank()) continue;
            if (!isLineWellFormed(line)) {
                throw new RuntimeException("Error: an odd amount of quotation marks on line: " + getCurrentLineNum());
            }

            String id = parseColumn(line, 1);

            if(currentLineNum == 1 && !isInt(id)) {
                continue;
            }
            if (!isInt(id)) {
                throw new RuntimeException("Id is not a number on line: " + getCurrentLineNum());
            }

            this.currentLineId = Integer.parseInt(id);
            String value = parseColumn(line, searchColumnNumber);
            this.currentValue = stripQuotes(value);
            return 1;
        }
        return -1;

    }

    public String getCurrentValue() {
        return this.currentValue;
    }

    public int getCurrentLineNum() {
        return currentLineNum;
    }

    public int getCurrentLineId() {
        return currentLineId;
    }

    public int getColumnCount() {
        return columnCount;
    }

    public void close() throws IOException {
        bufferedReader.close();
    }

    private String stripQuotes(String str) {

        if (str.length() < 2) return str;

        if (str.charAt(0) == '"' && str.charAt(str.length()-1) == '"') {
            return str.substring(1, str.length()-1);
        } else if (str.charAt(0) == '"') {
            return str.substring(1);
        } else if (str.charAt(str.length()-1) == '"') {
            return str.substring(0, str.length()-1);
        }

        return str;
    }
    private String parseColumn(String line, int columnToParse) {

        int currentColumn = 0;
        int nextCommaIndex = line.indexOf(',');
        int previousCommaIndex = -1;

        while (currentColumn < columnToParse) {
            if (nextCommaIndex < 0) break;

            while (nextCommaIndex >=0 && isQuoted(line, nextCommaIndex)) {
                nextCommaIndex = line.indexOf(',', nextCommaIndex+1);
            }
            if (nextCommaIndex < 0) break;

            currentColumn++;

            if (currentColumn == columnToParse -1) {
                previousCommaIndex = nextCommaIndex;
            }
            if (currentColumn == columnToParse) break;

            nextCommaIndex = line.indexOf(',', nextCommaIndex+1);
        }

        int endIndex = (nextCommaIndex < 0) ? line.length() : nextCommaIndex;
        if (currentColumn < columnToParse - 1) {
            return "";
        }
        return line.substring(previousCommaIndex + 1, endIndex);


    }

    private int countColumns(String line) {

        int columnCount = 0;

        if (!line.isBlank()) {
            columnCount++;
        }

        int nextCommaIndex = line.indexOf(',');

        while (nextCommaIndex >= 0) {
            while (isQuoted(line, nextCommaIndex)) {
                nextCommaIndex = line.indexOf(',', nextCommaIndex+1);
            }
            nextCommaIndex = line.indexOf(',', nextCommaIndex+1);
            columnCount++;
        }

        return columnCount;
    }

    private boolean isLineWellFormed(String line) {
        int quoteCount = 0;
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == '"') {
                quoteCount++;
            }
        }
        return quoteCount % 2 == 0;
    }

    private boolean isQuoted(String line, int commaIndex) {
        int quoteCount = 0;
        for (int i = 0; i < commaIndex; i++) {
            if (line.charAt(i) == '"') {
                quoteCount++;
            }
        }
        return quoteCount % 2 != 0;
    }


    private boolean isInt(String line) {

        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) < '0' || line.charAt(i) > '9') return false;
        }
        return true;

    }

}
