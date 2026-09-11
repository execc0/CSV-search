package org.example;

import org.example.comparator.SuffixComparator;
import org.example.csv.CsvParser;
import org.example.data.SearchDataBuilder;
import org.example.data.model.ColumnDataIndex;
import org.example.data.ColumnDataBuilder;
import org.example.data.SuffixDataBuilder;
import org.example.data.model.SearchDataIndex;
import org.example.data.model.SuffixDataIndex;
import org.example.search.ArraySearch;
import org.example.sorter.HeapSorter;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Program started");

        CsvParser csvParser = new CsvParser(Path.of(args[0]), Integer.parseInt(args[1]));

        for (int i = 0; i < 200; i ++) {
            csvParser.nextValue();
            System.out.println(csvParser.getCurrentValue() + " " + csvParser.getCurrentLineId());
        }

        ColumnDataBuilder columnDataBuilder = new ColumnDataBuilder(csvParser);
        ColumnDataIndex columnData = columnDataBuilder.build();
        SuffixDataBuilder suffixDataBuilder = new SuffixDataBuilder();
        SuffixDataIndex suffixData = suffixDataBuilder.build(columnData);

        SearchDataBuilder searchDataBuilder = new SearchDataBuilder(Path.of(args[2]));
        SearchDataIndex searchData = searchDataBuilder.build();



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

        System.out.println(new String(searchData.getAllBytes(), StandardCharsets.UTF_8));



    }
}