package org.example.console;

import java.nio.file.Path;

public class CommandLineArguments {

    private final Path pathToCsv;
    private final Path pathToQueries;
    private final Path pathToJson;
    private final int columnId;

    public CommandLineArguments(Path pathToCsv, Path pathToQueries, Path pathToJson, int columnId) {
        this.pathToCsv = pathToCsv;
        this.pathToQueries = pathToQueries;
        this.pathToJson = pathToJson;
        this.columnId = columnId;
    }

    public Path getPathToCsv() {
        return this.pathToCsv;
    }

    public Path getPathToQueries() {
        return this.pathToQueries;
    }

    public Path getPathToJson() {
        return this.pathToJson;
    }

    public int getColumnId() {
        return this.columnId;
    }

}
