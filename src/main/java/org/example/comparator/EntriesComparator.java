package org.example.comparator;

import org.example.data.model.SuffixDataIndex;
import org.example.search.SuffixSearcher;

public class EntriesComparator implements Comparator {

    private final SuffixSearcher suffixSearcher;
    private final SuffixDataIndex suffixData;

    public EntriesComparator(SuffixSearcher suffixSearcher, SuffixDataIndex suffixData) {
        this.suffixSearcher = suffixSearcher;
        this.suffixData = suffixData;
    }

    public int compare(int entryIndex1, int entryIndex2) {

        int i = suffixData.getLineOffset(entryIndex1);
        int j = suffixData.getLineOffset(entryIndex2);
        int entryEnd1 = findEntryEndByte(entryIndex1);
        int entryEnd2 = findEntryEndByte(entryIndex2);

        while (i < entryEnd1 && j < entryEnd2) {

            int byte1 = Byte.toUnsignedInt(suffixData.getTextByte(i));
            int byte2 = Byte.toUnsignedInt(suffixData.getTextByte(j));

            int compareResult = Integer.compare(byte1, byte2);

            if (compareResult != 0) {
                return compareResult;
            }
            i++;
            j++;

        }

        int lengthCompare = Integer.compare(entryEnd1 - i, entryEnd2 - j);
        if (lengthCompare != 0) return lengthCompare;
        return Integer.compare(suffixData.getLineId(entryIndex1),
                suffixData.getLineId(entryIndex2));

    }

    private int findEntryEndByte(int entryIndex) {
        int entryEnd;
        if (entryIndex+1 < suffixData.getLinesCount()) {
            entryEnd = suffixData.getLineOffset(entryIndex+1);
        } else {
            entryEnd = suffixData.getTextSize();
        }
        return entryEnd;
    }
}
