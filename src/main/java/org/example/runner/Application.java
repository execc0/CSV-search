package org.example.runner;

import org.example.console.CommandLineArgsParser;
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

        SearchDataBuilder searchDataBuilder;

        try {
            searchDataBuilder = new SearchDataBuilder(commandLineArgs.getPathToQueries());
        } catch (IOException e) {
            throw new RuntimeException("Error while opening a search queries file: " + e.getMessage());
        }

        SearchDataIndex searchData = searchDataBuilder.build();

        SearchIndexFactory searchIndexFactory = new SearchIndexFactory();
        SearchProcessor searchProcessor = searchIndexFactory.build(commandLineArgs.getPathToCsv(),
                commandLineArgs.getPathToQueries(),
                commandLineArgs.getColumnId());

        long[] timestamps = new long[searchData.getLinesCount()];
        long initFinishTime = System.nanoTime();

        final int[][] searchResults = searchProcessor.search(searchData, timestamps);
        long initTime = (initFinishTime - initStartTime) / 1_000_000;

        JsonResultWriter jsonResultWriter = new JsonResultWriter(searchData);
        try {
            jsonResultWriter.writeJson(commandLineArgs.getPathToJson(), searchResults, initTime, timestamps);
        } catch (IOException e) {
            throw new RuntimeException("Error while saving JSON: " + e.getMessage());
        }

    }

}
