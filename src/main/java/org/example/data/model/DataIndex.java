package org.example.data.model;

public class DataIndex {

    private final byte[] textStorage;
    private final int[] lineOffsets;

    public DataIndex(byte[] textStorage, int[] lineOffsets) {
        this.textStorage = textStorage;
        this.lineOffsets = lineOffsets;
    }

    public byte[] getAllBytes() {
        return this.textStorage;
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
