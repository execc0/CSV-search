package org.example.runner;

import org.example.console.CommandLineArguments;
import org.example.data.SearchDataBuilder;
import org.example.data.SearchIndexFactory;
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

        initFinishTime = System.nanoTime();
        initTime = (initFinishTime - initStartTime) / 1_000_000;

        timestamps = new long[searchData.getLinesCount()];
        searchResults = searchProcessor.search(searchData, timestamps);

        try {
            JsonResultWriter.writeJson(searchData, commandLineArgs.getPathToJson(), searchResults, initTime, timestamps);
        } catch (IOException e) {
            throw new RuntimeException("Error while saving JSON: " + e.getMessage());
        }

    }

    private SearchDataIndex buildSearchData() {
        SearchDataBuilder searchDataBuilder;
        try {
            searchDataBuilder = new SearchDataBuilder(commandLineArgs.getPathToQueries());
            return searchDataBuilder.build();
        } catch (IOException e) {
            throw new RuntimeException("Error while opening a search queries file: " + e.getMessage());

        }
    }

    private SearchProcessor buildSearchProcessor() throws IOException {
        SearchIndexFactory searchIndexFactory = new SearchIndexFactory();
        return searchIndexFactory.build(commandLineArgs.getPathToCsv(),
                commandLineArgs.getPathToQueries(),
                commandLineArgs.getColumnId());
    }


}
