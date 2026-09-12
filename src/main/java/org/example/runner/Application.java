package org.example.runner;

import org.example.console.CommandLineArguments;
import org.example.data.SearchDataBuilder;
import org.example.data.SearchProcessorFactory;
import org.example.data.model.SearchDataIndex;
import org.example.json.JsonResultWriter;
import org.example.service.SearchProcessor;

import java.io.IOException;

public class Application {

    private final CommandLineArguments commandLineArgs;

    public Application(CommandLineArguments commandLineArguments) {
        this.commandLineArgs = commandLineArguments;
    }

    public void run() throws IOException {

        long initStartTime = System.nanoTime();
        long initFinishTime;
        long initTime;
        long[] timestamps;
        int[][] searchResults;

        SearchDataIndex searchData = buildSearchData();
        SearchProcessor searchProcessor = buildSearchProcessor();

        timestamps = new long[searchData.getLinesCount()];

        initFinishTime = System.nanoTime();
        initTime = (initFinishTime - initStartTime) / 1_000_000;

        searchResults = searchProcessor.search(searchData, timestamps);

        try {
            JsonResultWriter.writeJson(searchData, commandLineArgs.getPathToJson(), searchResults, initTime, timestamps);
        } catch (IOException e) {
            throw new RuntimeException("Error while saving JSON: " + e.getMessage());
        }

    }

    private SearchDataIndex buildSearchData() throws IOException {
        SearchDataBuilder searchDataBuilder = new SearchDataBuilder(commandLineArgs.getPathToQueries());
        return searchDataBuilder.build();
    }

    private SearchProcessor buildSearchProcessor() throws IOException {
        SearchProcessorFactory searchProcessorFactory = new SearchProcessorFactory();
        return searchProcessorFactory.build(commandLineArgs.getPathToCsv(),
                commandLineArgs.getColumnId());
    }


}
