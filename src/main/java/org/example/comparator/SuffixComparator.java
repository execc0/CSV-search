package org.example.comparator;

import org.example.data.model.SuffixDataIndex;
import org.example.search.ArraySearcher;
import org.example.search.SuffixSearcher;

public class SuffixComparator implements Comparator {

    private final SuffixSearcher suffixSearcher;
    private final ArraySearcher arraySearch;
    private final SuffixDataIndex suffixDataIndex;


    public SuffixComparator(SuffixSearcher suffixSearcher, ArraySearcher arraySearch, SuffixDataIndex suffixDataIndex) {
        this.suffixSearcher = suffixSearcher;
        this.arraySearch = arraySearch;
        this.suffixDataIndex = suffixDataIndex;
    }

    public int compare(int suffixOffset1, int suffixOffset2) {

        int suffixEnd1 = suffixSearcher.findSuffixEndByte(suffixOffset1);
        int suffixEnd2 = suffixSearcher.findSuffixEndByte(suffixOffset2);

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


}
