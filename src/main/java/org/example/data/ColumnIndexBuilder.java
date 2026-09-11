package org.example.data;

import org.example.collection.ByteArray;
import org.example.collection.IntArray;
import org.example.csv.CsvParser;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ColumnIndexBuilder {

    public ColumnDataIndex build(CsvParser parser) throws IOException {

        IntArray lineIDs = new IntArray();
        IntArray lineOffsets = new IntArray();
        ByteArray textStorage = new ByteArray();

        while (parser.nextValue() != -1) {
            byte[] bytes = parser.getCurrentValue().getBytes(StandardCharsets.UTF_8);
            int lineID = parser.getCurrentLineId();
            int offset = textStorage.size();
            for (byte b : bytes) {
                textStorage.add(b);
            }
            lineOffsets.add(offset);
            lineIDs.add(lineID);
        }

        return new ColumnDataIndex(textStorage.toArray(), lineIDs.toArray(), lineOffsets.toArray());
    }

}
