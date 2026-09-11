package org.example.search;

import org.example.collection.IntArray;
import org.example.data.model.SuffixDataIndex;

public class SuffixSearcher {

    private final ArraySearcher arraySearch;
    private final SuffixDataIndex suffixDataIndex;

    public SuffixSearcher(ArraySearcher arraySearch, SuffixDataIndex suffixDataIndex) {
        this.arraySearch = arraySearch;
        this.suffixDataIndex = suffixDataIndex;
    }

    public int[] searchMatchingSuffixOffsetIndexes(byte[] target) {

        int lowerBound = lowerSuffixBound(target);
        System.out.println("lower: " + lowerBound);
        int upperBound = upperSuffixBound(target);
        System.out.println("upper: " + upperBound);
        IntArray offsetIndexes = new IntArray();
        for (int i = lowerBound; i < upperBound; i++) {
            offsetIndexes.add(i);
        }

        return offsetIndexes.toArray();

    }

    public int[] searchEntryIndexes(int[] suffixOffsetIndexes) {

        IntArray entryIndexes = new IntArray();

        for (int index: suffixOffsetIndexes) {
            int floor = arraySearch.floor(suffixDataIndex.getLineOffsets(), suffixDataIndex.getSuffixOffset(index));
            entryIndexes.add(floor);
        }

        return entryIndexes.toArray();

    }

    public int findSuffixEnd(int suffixOffset) {
        int upperBound = arraySearch.upperBound(suffixDataIndex.getLineOffsets(), suffixOffset);

        if (upperBound == suffixDataIndex.getLinesCount()) {
            return suffixDataIndex.getTextSize();
        }
        return suffixDataIndex.getLineOffset(upperBound);

    }

    private int lowerSuffixBound(byte[] target) {
        int left = 0;
        int right = suffixDataIndex.getSuffixOffsets().length;

        while (left < right) {
            int mid = left+(right-left)/2;
            int cmp = comparePrefix(target, suffixDataIndex.getSuffixOffset(mid));
            if (cmp > 0) {
                left = mid + 1;
            }
            if (cmp <= 0) {
                right = mid;
            }

        }

        return left;
    }

    private int upperSuffixBound(byte[] target) {
        int left = 0;
        int right = suffixDataIndex.getSuffixOffsets().length;

        while (left < right) {
            int mid = left+(right-left)/2;
            int cmp = comparePrefix(target, suffixDataIndex.getSuffixOffset(mid));
            if (cmp >= 0) {
                left = mid + 1;
            }
            if (cmp <0) {
                right = mid;
            }
        }
        return left;
    }


    private int comparePrefix(byte[] target, int suffixOffset) {

        int suffixEnd1 = findSuffixEnd(suffixOffset);
        int targetEnd = target.length;

        int i = suffixOffset;
        int j = 0;

        while (i < suffixEnd1 && j < targetEnd) {

            int byte1 = Byte.toUnsignedInt(suffixDataIndex.getTextByte(i));
            int byte2 = Byte.toUnsignedInt(target[j]);

            int compareResult = Integer.compare(byte2, byte1);

            if (compareResult != 0) {
                return compareResult;
            }
            i++;
            j++;

        }
        if (j == targetEnd) {
            return 0;
        }
        return 1;
    }


}
