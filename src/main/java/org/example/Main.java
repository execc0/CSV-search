package org.example;

import org.example.comparator.SuffixComparator;
import org.example.csv.CsvParser;
import org.example.data.ColumnDataIndex;
import org.example.data.ColumnIndexBuilder;
import org.example.data.SuffixDataBuilder;
import org.example.data.SuffixDataIndex;
import org.example.search.ArraySearch;
import org.example.sorter.HeapSorter;

import java.io.IOException;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Program started");

        CsvParser csvParser = new CsvParser(Path.of(args[0]), Integer.parseInt(args[1]));

        for (int i = 0; i < 200; i ++) {
            csvParser.nextValue();
            System.out.println(csvParser.getCurrentValue() + " " + csvParser.getCurrentLineId());
        }

        ColumnIndexBuilder columnIndexBuilder = new ColumnIndexBuilder(csvParser);

        ColumnDataIndex columnData = columnIndexBuilder.build();

        SuffixDataBuilder suffixDataBuilder = new SuffixDataBuilder();

        SuffixDataIndex suffixData = suffixDataBuilder.build(columnData);

        HeapSorter heapSorter = new HeapSorter();

        int[] suffixOffsets = suffixData.getSuffixOffsets();
        for (int i = 0; i < suffixData.getSuffixOffsets().length; i++) {
            System.out.println(suffixOffsets[i]);
        }

        heapSorter.sort(suffixData.getSuffixOffsets(), new SuffixComparator(new ArraySearch(), suffixData));

        suffixOffsets = suffixData.getSuffixOffsets();
        for (int i = 0; i < suffixData.getSuffixOffsets().length; i++) {
            System.out.println(suffixOffsets[i]);
        }



    }
}