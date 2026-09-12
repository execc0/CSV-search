package org.example.data.model;


public class ColumnDataIndex extends DataIndex {

    private final int[] lineIds;
    private int[] queryRanks;
    private boolean isAllNumbers;


    public ColumnDataIndex(byte[] textStorage, int[] lineIDs, int[] lineOffsets, boolean isAllNumbers) {
        super(textStorage, lineOffsets);
        this.lineIds = lineIDs;
        this.isAllNumbers = isAllNumbers;
    }

    public void setQueryRanks(int[] queryRanksArray) {
        this.queryRanks = queryRanksArray;
    }

    public int getQueryRank(int entryIndex) {
        return queryRanks[entryIndex];
    }

    public int[] getQueryRanks() {
        return this.queryRanks;
    }

    public int size() {
        return lineIds.length;
    }

    public boolean isAllNumbers() {
        return isAllNumbers;
    }

    public void setIsAllNumbers(boolean value) {
        isAllNumbers = value;
    }

    public int getLineId(int entryIndex) {
        return lineIds[entryIndex];
    }



}
