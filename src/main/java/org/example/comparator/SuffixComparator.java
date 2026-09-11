package org.example.comparator;

import org.example.data.SuffixDataIndex;
import org.example.search.ArraySearch;

public class SuffixComparator implements Comparator {

    private final ArraySearch arraySearch;
    private final SuffixDataIndex suffixDataIndex;


    public SuffixComparator(ArraySearch arraySearch, SuffixDataIndex suffixDataIndex1) {
        this.arraySearch = arraySearch;
        this.suffixDataIndex = suffixDataIndex1;
    }

    public int compare(int suffixOffset1, int suffixOffset2) {

        int suffixEnd1 = findSuffixEnd(suffixOffset1);
        int suffixEnd2 = findSuffixEnd(suffixOffset2);

        int i = suffixOffset1;
        int j = suffixOffset2;

        while (i < suffixEnd1 && j < suffixEnd2) {

            int byte1 = Byte.toUnsignedInt(suffixDataIndex.getTextByte(i));
            int byte2 = Byte.toUnsignedInt(suffixDataIndex.getTextByte(j));

            int compareResult = Integer.compare(byte1, byte2);

            if (compareResult != 0) {
                return compareResult;
            }
            i++;
            j++;

        }

        return Integer.compare(suffixEnd1 - suffixOffset1, suffixEnd2 - suffixOffset2);

    }

    private int findSuffixEnd(int suffixOffset) {
        int upperBound = arraySearch.upperBound(suffixDataIndex.getLineOffsets(), suffixOffset);

        if (upperBound == suffixDataIndex.getLinesCount()) {
            return suffixDataIndex.getTextSize();
        }
        return suffixDataIndex.getLineOffset(upperBound);

    }

}
