package org.example.data;

import org.example.collection.IntArray;

import java.nio.file.Path;

public class SuffixDataBuilder {

    private final Path pathToFile;

    public SuffixDataBuilder(Path pathToFile, int searchColumnIndex) {
        this.pathToFile = pathToFile;
    }

    public SuffixDataIndex build(ColumnDataIndex columnData) {
        IntArray suffixOffsets = new IntArray(columnData.getTextSize());
        for (int i = 0; i < columnData.getTextSize(); i++) {
            suffixOffsets.add(i);
        }
        return new SuffixDataIndex(columnData, suffixOffsets.toArray());
    }


}
