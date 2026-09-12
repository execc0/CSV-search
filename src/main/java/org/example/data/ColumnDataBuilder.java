package org.example.data;

import org.example.collection.ByteArray;
import org.example.collection.IntArray;
import org.example.comparator.Comparator;
import org.example.comparator.EntriesComparator;
import org.example.comparator.NumbersComparator;
import org.example.csv.CsvParser;
import org.example.data.model.ColumnDataIndex;
import org.example.pattern.NumberPatternChecker;
import org.example.search.SuffixSearcher;
import org.example.sorter.HeapSorter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ColumnDataBuilder {

    private final CsvParser parser;
    private final HeapSorter heapSorter;

    public ColumnDataBuilder(CsvParser parser, HeapSorter heapSorter) {
        this.parser = parser;
        this.heapSorter = heapSorter;
    }

    public ColumnDataIndex build() throws IOException {

        IntArray lineIDs = new IntArray();
        IntArray lineOffsets = new IntArray();
        ByteArray textStorage = new ByteArray();
        boolean isAllNumbers = true;

        try {
            while (parser.nextValue() != -1) {
                String line = parser.getCurrentValue();
                byte[] bytes = line.getBytes(StandardCharsets.UTF_8);
                if (!NumberPatternChecker.isNumeric(line)) isAllNumbers = false;
                int lineID = parser.getCurrentLineId();
                int offset = textStorage.size();
                for (byte b : bytes) {
                    textStorage.add(b);
                }
                lineOffsets.add(offset);
                lineIDs.add(lineID);
            }
        } catch (IOException e) {
            throw new RuntimeException("An exception has occurred while reading a CSV file: " + e.getMessage());
        } finally {
            parser.close();
        }

        return buildColumnData(textStorage.toArray(), lineIDs.toArray(), lineOffsets.toArray(), isAllNumbers);


    }

    private ColumnDataIndex buildColumnData(byte[] textStorage, int[] lineIDs, int[] lineOffsets, boolean isAllNumbers) {

        ColumnDataIndex columnDataIndex = new ColumnDataIndex(textStorage, lineIDs,
                lineOffsets, isAllNumbers);

        Comparator comparator;
        if (isAllNumbers) {
            comparator = new NumbersComparator(columnDataIndex);
        } else {
            comparator = new EntriesComparator(columnDataIndex);
        }

        int[] queryRanksArray = buildQueryRanksArray(columnDataIndex, comparator);
        columnDataIndex.setQueryRanks(queryRanksArray);
        return columnDataIndex;

    }

    private int[] buildQueryRanksArray(ColumnDataIndex columnDataIndex, Comparator comparator) {
        int[] orderArray = new int[columnDataIndex.getLinesCount()];
        for (int i = 0; i<orderArray.length; i++){
            orderArray[i] = i;
        }
        heapSorter.sort(orderArray, comparator);
        int[] queryRanks = new int[orderArray.length];
        for (int i = 0; i<orderArray.length; i++) {
            queryRanks[orderArray[i]] = i;
        }
        return queryRanks;
    }

}
