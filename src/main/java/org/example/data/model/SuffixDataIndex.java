package org.example.data.model;

public class SuffixDataIndex {

    private final ColumnDataIndex columnData;
    private final int[] suffixOffsets;

    public SuffixDataIndex(ColumnDataIndex columnData, int[] suffixOffsets) {
        this.columnData = columnData;
        this.suffixOffsets = suffixOffsets;
    }

    public ColumnDataIndex getColumnData() {
        return this.columnData;
    }

    public boolean isAllNumbers() {
        return columnData.isAllNumbers();
    }

    public byte getTextByte(int index) {
        return columnData.getTextByte(index);
    }

    public int[] getLineOffsets() {
        return columnData.getLineOffsets();
    }

    public int getTextSize() {
        return columnData.getTextSize();
    }

    public int getLineId(int entryIndex) {
        return columnData.getLineId(entryIndex);
    }

    public int getLinesCount() {
        return columnData.size();
    }

    public int getLineOffset(int index) {
        return columnData.getLineOffset(index);
    }

    public int[] getSuffixOffsets() {
        return suffixOffsets;
    }

    public int getSuffixOffset(int index) {
        return this.suffixOffsets[index];
    }

    public byte[] getTextBytes() {
        return columnData.getAllBytes();
    }



}
