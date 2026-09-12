package org.example.data;

import org.example.collection.ByteArray;
import org.example.collection.IntArray;
import org.example.csv.CsvParser;
import org.example.data.model.ColumnDataIndex;
import org.example.pattern.NumberPatternChecker;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ColumnDataBuilder {

    private final CsvParser parser;

    public ColumnDataBuilder(CsvParser parser) {
        this.parser = parser;
    }

    public ColumnDataIndex build() throws IOException {

        IntArray lineIDs = new IntArray();
        IntArray lineOffsets = new IntArray();
        ByteArray textStorage = new ByteArray();
        boolean isAllNumbers = true;

        try {
            while (parser.nextValue() != -1) {
                String line = parser.getCurrentValue();
                byte[] bytes = line.getBytes(StandardCharsets.UTF_8);
                if (!NumberPatternChecker.isNumeric(line)) isAllNumbers = false;
                int lineID = parser.getCurrentLineId();
                int offset = textStorage.size();
                for (byte b : bytes) {
                    textStorage.add(b);
                }
                lineOffsets.add(offset);
                lineIDs.add(lineID);
            }
        } catch (IOException e) {
            throw new RuntimeException("An exception has occurred while reading a CSV file: " + e.getMessage());
        } finally {
            parser.close();
        }

        return new ColumnDataIndex(textStorage.toArray(), lineIDs.toArray(), lineOffsets.toArray(), isAllNumbers);
    }

}
