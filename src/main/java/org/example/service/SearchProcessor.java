package org.example.service;

import org.example.collection.IntArray;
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

    public SearchProcessor(SuffixSearcher suffixSearcher, HeapSorter heapSorter) {
        this.suffixSearcher = suffixSearcher;
        this.heapSorter = heapSorter;
    }

    public void search(SuffixDataIndex suffixData, SearchDataIndex searchData) {

        byte[] searchBytes = searchData.getAllBytes();
        IntArray suffixOffsetIndexes = new IntArray();

        for (int i = 1; i < searchData.getLinesCount() - 1; i++) {
            int start = searchData.getLineOffset(i-1);
            int end = searchData.getLineOffset(i);

            if (i+1 == searchData.getLinesCount()) {
                end = searchData.getTextSize();
            }

            byte[] word = Arrays.copyOfRange(searchBytes, start, end);

            int[] temp = suffixSearcher.searchSuffixOffsetIndexes(word);

            for (int index: temp) {
                suffixOffsetIndexes.add(index);
            }
        }

        int[] entryIndexes = suffixSearcher.searchEntryIndexes(suffixOffsetIndexes.toArray());

        entryIndexes = deduplicate(entryIndexes);


        heapSorter.sort(entryIndexes, new EntriesComparator(suffixSearcher, suffixData));

    }

    private int[] deduplicate(int[] array) {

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
