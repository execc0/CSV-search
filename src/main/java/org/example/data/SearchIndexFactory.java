package org.example.data;

import org.example.comparator.SuffixComparator;
import org.example.csv.CsvParser;
import org.example.data.model.ColumnDataIndex;

import org.example.data.model.SuffixDataIndex;
import org.example.search.ArraySearcher;
import org.example.search.SuffixSearcher;
import org.example.service.SearchProcessor;
import org.example.sorter.HeapSorter;

import java.io.IOException;
import java.nio.file.Path;

public class SearchIndexFactory {

    public SearchProcessor build(Path pathToCsv, Path pathToQueries, int columnId) throws IOException {

        CsvParser csvParser;
        try {
            csvParser = new CsvParser(pathToCsv, columnId);
        } catch (IOException e) {
            throw new RuntimeException("Error while opening a CSV file: " + e.getMessage());
        }
        HeapSorter heapSorter = new HeapSorter();

        ColumnDataBuilder columnDataBuilder = new ColumnDataBuilder(csvParser, heapSorter);
        ColumnDataIndex columnData = columnDataBuilder.build();
        SuffixDataBuilder suffixDataBuilder = new SuffixDataBuilder();
        SuffixDataIndex suffixData = suffixDataBuilder.build(columnData);

        ArraySearcher arraySearcher = new ArraySearcher();
        SuffixSearcher suffixSearcher = new SuffixSearcher(arraySearcher, suffixData);


        heapSorter.sort(suffixData.getSuffixOffsets(), new SuffixComparator(suffixSearcher, arraySearcher, suffixData));

        return new SearchProcessor(suffixSearcher, heapSorter, suffixData);

    }

}
