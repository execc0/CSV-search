package org.example.data;

import org.example.csv.CsvParser;

import java.io.IOException;

public class ColumnIndexBuilder {

    public ColumnDataIndex build(CsvParser parser) throws IOException {
        ColumnDataIndex index = new ColumnDataIndex();
        while (parser.nextValue() != -1) {
            index.addEntry(parser.getCurrentValue(), parser.getCurrentLineNum());
        }
        return index;
    }

}
