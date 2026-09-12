package org.example.search;

import org.example.data.model.SuffixDataIndex;

public class SuffixSearcher {

    private final ArraySearcher arraySearch;
    private final SuffixDataIndex suffixDataIndex;

    public SuffixSearcher(ArraySearcher arraySearch, SuffixDataIndex suffixDataIndex) {
        this.arraySearch = arraySearch;
        this.suffixDataIndex = suffixDataIndex;
    }

    public int[] searchMatchingSuffixOffsetIndexes(byte[] target) {

        int lowerBound = lowerBoundSuffixOffsetIndex(target);
        int upperBound = upperBoundSuffixOffsetIndex(target);
        int[] offsetIndexes = new int[upperBound-lowerBound];

        for (int i = lowerBound; i < upperBound; i++) {
            offsetIndexes[i-lowerBound] = i;
        }

        return offsetIndexes;

    }

    public int[] searchEntryIndexes(int[] suffixOffsetIndexes) {

        int[] entryIndexes = new int[suffixOffsetIndexes.length];

        for (int i = 0; i<suffixOffsetIndexes.length; i++) {
            int floor = arraySearch.floor(suffixDataIndex.getLineOffsets(), suffixDataIndex.getSuffixOffset(suffixOffsetIndexes[i]));
            entryIndexes[i] = floor;
        }

        return entryIndexes;

    }

    public int findSuffixEndByte(int suffixOffset) {
        int upperBoundIndex = arraySearch.upperBound(suffixDataIndex.getLineOffsets(), suffixOffset);

        if (upperBoundIndex == suffixDataIndex.getLinesCount()) {
            return suffixDataIndex.getTextSize();
        }
        return suffixDataIndex.getLineOffset(upperBoundIndex);

    }

    private int lowerBoundSuffixOffsetIndex(byte[] target) {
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

    private int upperBoundSuffixOffsetIndex(byte[] target) {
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

        int suffixEnd1 = findSuffixEndByte(suffixOffset);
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
