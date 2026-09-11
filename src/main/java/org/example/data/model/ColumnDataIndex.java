package org.example.data.model;


public class ColumnDataIndex extends DataIndex {

    private final int[] lineIds;


    public ColumnDataIndex(byte[] textStorage, int[] lineIDs, int[] lineOffsets) {
        super(textStorage, lineOffsets);
        this.lineIds = lineIDs;
    }

    public int size() {
        return lineIds.length;
    }

    public int getLineId(int entryIndex) {
        return lineIds[entryIndex];
    }



}
