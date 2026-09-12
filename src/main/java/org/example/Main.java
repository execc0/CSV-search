package org.example;


import org.example.comparator.SuffixComparator;
import org.example.console.CommandLineArgsParser;
import org.example.console.CommandLineArguments;
import org.example.csv.CsvParser;
import org.example.data.SearchDataBuilder;
import org.example.data.SearchIndexFactory;
import org.example.data.model.ColumnDataIndex;
import org.example.data.ColumnDataBuilder;
import org.example.data.SuffixDataBuilder;
import org.example.data.model.SearchDataIndex;
import org.example.data.model.SuffixDataIndex;
import org.example.runner.Application;
import org.example.search.ArraySearcher;
import org.example.search.SuffixSearcher;
import org.example.service.SearchProcessor;
import org.example.sorter.HeapSorter;


import java.io.IOException;
import java.nio.file.Path;


public class Main {
    public static void main(String[] args) throws IOException {

        System.out.println("Application started");

        CommandLineArgsParser commandLineArgsParser = new CommandLineArgsParser();
        CommandLineArguments commandLineArgs = commandLineArgsParser.parse(args);

        Application application = new Application(commandLineArgs);
        application.run();

        System.out.println("Application finished. Exiting...");


    }

}