package org.example.console;

import java.nio.file.Path;

public class CommandLineArgsParser {

    public CommandLineArguments parse(String[] args) {

        Path pathToCsv = null;
        Path pathToQueries = null;
        Path pathToJson = null;
        int columnId = -1;

        try {
            for (int i = 0; i < args.length; i++) {
                switch(args[i]) {

                    case "--data":
                        i++;
                        pathToCsv = Path.of(tryToParseArgument(args, i, args[i]));
                        break;

                    case "--input-file":
                        i++;
                        pathToQueries = Path.of(tryToParseArgument(args, i, args[i]));
                        break;

                    case "--output-file":
                        i++;
                        pathToJson = Path.of(tryToParseArgument(args, i, args[i]));
                        break;

                    case "--indexed-column-id":
                        i++;
                        columnId = Integer.parseInt(tryToParseArgument(args, i, args[i]));
                        break;

                    default:
                        throw new RuntimeException("Error: unknown argument: " + args[i]);
                }

            }
        } catch (RuntimeException e) {
            throw new RuntimeException("Error while parsing arguments: " + e.getMessage());
        }

        if (pathToCsv == null || pathToQueries == null || pathToJson == null || columnId < 0) {
            throw new RuntimeException("Error while parsing arguments. The expected number of arguments is 4." +
                    "\n The expected format is:\n" +
                    "--data /home/test/airports.csv --indexed-column-id 3 --input-file " +
                    "/temp/input1.txt --output-file /temp/result1.json");
        }

        return new CommandLineArguments(pathToCsv, pathToQueries, pathToJson, columnId);
    }

    private String tryToParseArgument(String[] args, int i, String argument) {
        if (i >= args.length) {
            throw new RuntimeException("Value not found for an argument: " + argument);
        }
        return args[i];

    }

}
