package org.example.service;

import org.example.comparator.EntriesComparator;
import org.example.data.model.SearchDataIndex;
import org.example.data.model.SuffixDataIndex;
import org.example.search.ArraySearcher;
import org.example.search.SuffixSearcher;
import org.example.sorter.HeapSorter;

import java.util.Arrays;

public class SearchProcessor {

    private final SuffixSearcher suffixSearcher;
    private final HeapSorter heapSorter;
    private final SuffixDataIndex suffixData;
    private final ArraySearcher arraySearcher;

    public SearchProcessor(SuffixSearcher suffixSearcher, HeapSorter heapSorter, SuffixDataIndex suffixData, ArraySearcher arraySearcher) {
        this.suffixSearcher = suffixSearcher;
        this.heapSorter = heapSorter;
        this.suffixData = suffixData;
        this.arraySearcher = arraySearcher;
    }

    public int[][] search(SearchDataIndex searchData) {

        byte[] searchBytes = searchData.getAllBytes();
        int[][] resultIdsArray = new int[searchData.getLinesCount()][];

        for (int i=0; i < searchData.getLinesCount(); i++) {

            int start = searchData.getLineOffset(i);
            int end;
            if (i+1 < searchData.getLinesCount()) {
                end = searchData.getLineOffset(i+1);
            } else {
                end = searchData.getTextSize();
            }

            byte[] word = Arrays.copyOfRange(searchBytes, start, end);

            System.out.println(new String(word));
            int[] temp = suffixSearcher.searchMatchingSuffixOffsetIndexes(word);

            System.out.println(Arrays.toString(temp));

            int[] entryIndexes = suffixSearcher.searchEntryIndexes(temp);
            entryIndexes = deduplicate(entryIndexes);
            System.out.println("Entry indexes: " + Arrays.toString(entryIndexes));
            heapSorter.sort(entryIndexes, new EntriesComparator(suffixSearcher, suffixData));
            System.out.println("Entry indexes sorted: " + Arrays.toString(entryIndexes));
            resultIdsArray[i] = searchForEntryIDs(entryIndexes);
            System.out.println(Arrays.toString(resultIdsArray[i]));

        }

        return resultIdsArray;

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

        heapSorter.sort(array, (x, y) -> Integer.compare(x, y));

        int n = 1;
        for (int i = 1; i < array.length; i++) {
            if (array[i] != array[i - 1]) {
                array[n] = array[i];
                n = n + 1;
            }
        }
        return Arrays.copyOf(array, n);

    }

}
