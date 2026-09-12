package org.example.service;

import org.example.comparator.Comparator;
import org.example.comparator.EntriesComparator;
import org.example.comparator.NumbersComparator;
import org.example.data.model.SearchDataIndex;
import org.example.data.model.SuffixDataIndex;
import org.example.search.SuffixSearcher;
import org.example.sorter.HeapSorter;

import java.lang.reflect.Array;
import java.util.Arrays;

public class SearchProcessor {

    private final SuffixSearcher suffixSearcher;
    private final HeapSorter heapSorter;
    private final SuffixDataIndex suffixData;
    private final boolean[] seenStamps;

    public SearchProcessor(SuffixSearcher suffixSearcher, HeapSorter heapSorter, SuffixDataIndex suffixData) {
        this.suffixSearcher = suffixSearcher;
        this.heapSorter = heapSorter;
        this.suffixData = suffixData;
        seenStamps = new boolean[suffixData.getLinesCount()];
    }

    public int[][] search(SearchDataIndex searchData, long[] times) {

        byte[] searchBytes = searchData.getAllBytes();
        int[][] resultIdsArray = new int[searchData.getLinesCount()][];
        boolean isAllNumbers = suffixData.isAllNumbers();
        Comparator comparator;
        if (isAllNumbers) {
            comparator = new NumbersComparator(suffixSearcher, suffixData);
        } else {
            comparator = new EntriesComparator(suffixSearcher, suffixData);
        }

        for (int i=0; i < searchData.getLinesCount(); i++) {

            int start = searchData.getLineOffset(i);
            int end;
            if (i+1 < searchData.getLinesCount()) {
                end = searchData.getLineOffset(i+1);
            } else {
                end = searchData.getTextSize();
            }

            byte[] query = Arrays.copyOfRange(searchBytes, start, end);

            long searchStart = System.nanoTime();
            resultIdsArray[i] = searchOne(query, comparator);
            long searchEnd = System.nanoTime();
            times[i] = (searchEnd - searchStart) / 1_000_000;

        }

        return resultIdsArray;

    }

    private int[] searchOne(byte[] query, Comparator comparator) {
        int[] suffixOffsets = suffixSearcher.searchMatchingSuffixOffsetIndexes(query);
        int[] entryIndexes  = suffixSearcher.searchEntryIndexes(suffixOffsets);
        entryIndexes = deduplicate(entryIndexes);
        heapSorter.sort(entryIndexes, comparator);
        return searchForEntryIDs(entryIndexes);
    }

    private int[] searchForEntryIDs(int[] entryIndexes) {
        int[] entryIDs = new int[entryIndexes.length];

        for (int i = 0; i < entryIndexes.length; i++) {
            entryIDs[i] = suffixData.getLineId(entryIndexes[i]);
        }

        return entryIDs;

    }

    private int[] deduplicate(int[] array) {

        if (array.length == 0) return array;
        int uniqueCount = 0;
        int[] uniqueEntries = new int[array.length];

        for (int i = 0; i<array.length; i++) {
            if (!seenStamps[array[i]]) {
                uniqueEntries[uniqueCount] = array[i];
                uniqueCount++;
            }
            seenStamps[array[i]] = true;
        }
        for (int i = 0; i<uniqueCount; i++) {
            seenStamps[uniqueEntries[i]] = false;
        }

        return Arrays.copyOfRange(uniqueEntries, 0, uniqueCount);

    }

}
