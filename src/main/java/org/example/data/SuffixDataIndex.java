package org.example.data;

public class SuffixDataIndex {

    private final ColumnDataIndex columnData;
    private final int[] suffixOffsets;

    public SuffixDataIndex(ColumnDataIndex columnData, int[] suffixOffsets) {

        this.columnData = columnData;
        this.suffixOffsets = suffixOffsets;

    }


}
