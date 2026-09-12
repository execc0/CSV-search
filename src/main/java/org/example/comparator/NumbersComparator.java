package org.example.comparator;

import org.example.data.model.SuffixDataIndex;
import org.example.search.SuffixSearcher;

public class NumbersComparator implements Comparator {

    private final SuffixSearcher suffixSearcher;
    private final SuffixDataIndex suffixData;

    public NumbersComparator(SuffixSearcher suffixSearcher, SuffixDataIndex suffixData) {
        this.suffixSearcher = suffixSearcher;
        this.suffixData = suffixData;
    }

    public int compare(int entryIndex1, int entryIndex2) {

        int entryStart1 = suffixData.getLineOffset(entryIndex1);
        int entryStart2 = suffixData.getLineOffset(entryIndex2);

        int entryEnd1 = findEntryEndByte(entryIndex1);
        int entryEnd2 = findEntryEndByte(entryIndex2);

        boolean isNegative1 = (suffixData.getTextByte(entryStart1) == '-');
        boolean isNegative2 = (suffixData.getTextByte(entryStart2) == '-');

        if (isNegative1 != isNegative2) return isNegative1 ? -1 : 1;

        int cmp = 0;

        if (isNegative1) {
            cmp = -compareNumerals(entryStart1+1, entryEnd1, entryStart2+1, entryEnd2);
        }
        if (!isNegative1) {
            cmp = compareNumerals(entryStart1, entryEnd1, entryStart2, entryEnd2);
        }

        if (cmp == 0) {
            return Integer.compare(suffixData.getLineId(entryIndex1), suffixData.getLineId(entryIndex2));
        } else return cmp;
    }

    private int compareNumerals(int numStart1, int numEnd1, int numStart2, int numEnd2) {

        int bytePtr1 = numStart1;
        int bytePtr2 = numStart2;

        // removing leading zeroes
        while (bytePtr1<numEnd1 && suffixData.getTextByte(bytePtr1) == '0') bytePtr1++;
        while (bytePtr2<numEnd2 && suffixData.getTextByte(bytePtr2) == '0') bytePtr2++;

        // check for the integer length
        int length1 = getIntegerPartLength(bytePtr1, numEnd1);
        int length2 = getIntegerPartLength(bytePtr2, numEnd2);
        if (length1 != length2) {
            return Integer.compare(length1, length2);
        }

        int i = 0;
        int j = 0;

        // compare the integer parts
        while (i < length1 && j < length2) {

            int byte1 = Byte.toUnsignedInt(suffixData.getTextByte(bytePtr1 + i));
            int byte2 = Byte.toUnsignedInt(suffixData.getTextByte(bytePtr2 + j));

            int compareResult = Integer.compare(byte1, byte2);

            if (compareResult != 0) {
                return compareResult;
            }
            i++;
            j++;

        }

        bytePtr1 = bytePtr1 + length1;
        bytePtr2 = bytePtr2 + length2;
        // step over the dot
        if(bytePtr1 < numEnd1) bytePtr1++;
        if(bytePtr2 < numEnd2) bytePtr2++;

        // compare the float part
        while (bytePtr1 < numEnd1 || bytePtr2 < numEnd2) {

            int byte1;
            if (bytePtr1 < numEnd1) {
                byte1 = Byte.toUnsignedInt(suffixData.getTextByte(bytePtr1));
            } else byte1 = '0';
            int byte2;
            if (bytePtr2 < numEnd2) {
                byte2 = Byte.toUnsignedInt(suffixData.getTextByte(bytePtr2));
            } else byte2 = '0';;

            int compareResult = Integer.compare(byte1, byte2);

            if (compareResult != 0) {
                return compareResult;
            }
            bytePtr1++;
            bytePtr2++;

        }
        return 0;
    }

    private int getIntegerPartLength(int numStart, int numEnd) {

        int i = numStart;
        int len = 0;
        while (i < numEnd && suffixData.getTextByte(i) != '.') {
            i++;
            len++;
        }

        return len;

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
