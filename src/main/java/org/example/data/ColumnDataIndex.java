package org.example.data;


public class ColumnDataIndex {

    private final byte[] textStorage;
    private final int[] lineIds;
    private final int[] lineOffsets;


    public ColumnDataIndex(byte[] textStorage, int[] lineIDs, int[] lineOffsets) {
        this.textStorage = textStorage;
        this.lineIds = lineIDs;
        this.lineOffsets = lineOffsets;
    }

    public int size() {
        return lineIds.length;
    }

    public int getLineId(int entryIndex) {
        return lineIds[entryIndex];
    }

    public int getTextSize() {
        return textStorage.length;
    }

    public int getOffset(int entryIndex) {
        return lineOffsets[entryIndex];
    }

    public int[] getLineOffsets() {
        return lineOffsets;
    }

    public byte getByte(int index) {
        return textStorage[index];
    }


}
