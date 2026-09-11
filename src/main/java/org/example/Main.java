package org.example;


import org.example.comparator.SuffixComparator;
import org.example.csv.CsvParser;
import org.example.data.SearchDataBuilder;
import org.example.data.model.ColumnDataIndex;
import org.example.data.ColumnDataBuilder;
import org.example.data.SuffixDataBuilder;
import org.example.data.model.SearchDataIndex;
import org.example.data.model.SuffixDataIndex;
import org.example.search.ArraySearcher;
import org.example.search.SuffixSearcher;
import org.example.service.SearchProcessor;
import org.example.sorter.HeapSorter;


import java.io.IOException;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) throws IOException {

        long initStartTime = System.currentTimeMillis();
        System.out.println("Program started");

        CsvParser csvParser = new CsvParser(Path.of(args[0]), Integer.parseInt(args[1]));


        ColumnDataBuilder columnDataBuilder = new ColumnDataBuilder(csvParser);
        ColumnDataIndex columnData = columnDataBuilder.build();
        SuffixDataBuilder suffixDataBuilder = new SuffixDataBuilder();
        SuffixDataIndex suffixData = suffixDataBuilder.build(columnData);

        SearchDataBuilder searchDataBuilder = new SearchDataBuilder(Path.of(args[2]));
        SearchDataIndex searchData = searchDataBuilder.build();
        ArraySearcher arraySearcher = new ArraySearcher();
        SuffixSearcher suffixSearcher = new SuffixSearcher(arraySearcher, suffixData);

        HeapSorter heapSorter = new HeapSorter();
        heapSorter.sort(suffixData.getSuffixOffsets(), new SuffixComparator(suffixSearcher, arraySearcher, suffixData));

        SearchProcessor searchProcessor = new SearchProcessor(suffixSearcher, heapSorter, suffixData, arraySearcher);
        long initFinishTime = System.currentTimeMillis();

        final int[][] searchResults = searchProcessor.search(searchData);


        for (int[] searchResult : searchResults) {
            for (int i : searchResult) {
                System.out.print(i + ", ");
            }
            if (searchResult.length > 0) {
                System.out.println();
            }
        }

    }

}