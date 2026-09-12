package org.example.comparator;

import org.example.data.model.ColumnDataIndex;

public class EntriesComparator implements Comparator {

    private final ColumnDataIndex columnData;

    public EntriesComparator(ColumnDataIndex columnData) {

        this.columnData = columnData;
    }

    public int compare(int entryIndex1, int entryIndex2) {

        int i = columnData.getLineOffset(entryIndex1);
        int j = columnData.getLineOffset(entryIndex2);
        int entryEnd1 = findEntryEndByte(entryIndex1);
        int entryEnd2 = findEntryEndByte(entryIndex2);

        while (i < entryEnd1 && j < entryEnd2) {

            int byte1 = Byte.toUnsignedInt(columnData.getTextByte(i));
            int byte2 = Byte.toUnsignedInt(columnData.getTextByte(j));

            int compareResult = Integer.compare(byte1, byte2);

            if (compareResult != 0) {
                return compareResult;
            }
            i++;
            j++;

        }

        int lengthCompare = Integer.compare(entryEnd1 - i, entryEnd2 - j);
        if (lengthCompare != 0) return lengthCompare;
        return Integer.compare(columnData.getLineId(entryIndex1),
                columnData.getLineId(entryIndex2));

    }

    private int findEntryEndByte(int entryIndex) {
        int entryEnd;
        if (entryIndex+1 < columnData.getLinesCount()) {
            entryEnd = columnData.getLineOffset(entryIndex+1);
        } else {
            entryEnd = columnData.getTextSize();
        }
        return entryEnd;
    }
}
