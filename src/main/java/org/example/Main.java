package org.example;


import org.example.console.CommandLineArgsParser;
import org.example.console.CommandLineArguments;
import org.example.runner.Application;


import java.io.IOException;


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