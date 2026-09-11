package org.example.data;

import org.example.collection.IntArray;
import org.example.data.model.ColumnDataIndex;
import org.example.data.model.SuffixDataIndex;


public class SuffixDataBuilder {

    public SuffixDataIndex build(ColumnDataIndex columnData) {
        IntArray suffixOffsets = new IntArray(columnData.getTextSize());
        for (int i = 0; i < columnData.getTextSize(); i++) {
            suffixOffsets.add(i);
        }
        return new SuffixDataIndex(columnData, suffixOffsets.toArray());
    }


}
