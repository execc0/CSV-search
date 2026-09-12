package org.example.data;

import org.example.collection.ByteArray;
import org.example.collection.IntArray;
import org.example.data.model.SearchDataIndex;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class SearchDataBuilder {

    private final BufferedReader bufferedReader;

    public SearchDataBuilder(Path pathToFile) {
        try {
            this.bufferedReader = Files.newBufferedReader(pathToFile, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new RuntimeException("Error while opening a search queries file: " + e.getMessage());
        }
    }

    public SearchDataIndex build() throws IOException {

        IntArray offsetArray = new IntArray();
        ByteArray textStorage = new ByteArray();
        String line;

        try {
            while ((line = bufferedReader.readLine()) != null) {
                byte[] bytes = line.getBytes(StandardCharsets.UTF_8);
                int offset = textStorage.size();
                for (byte b: bytes) {
                    textStorage.add(b);
                }
                offsetArray.add(offset);

            }

        } catch (IOException e) {
            throw new RuntimeException("An exception has occurred while reading a text queries file: " + e.getMessage());
        } finally {
            bufferedReader.close();
        }

        return new SearchDataIndex(textStorage.toArray(), offsetArray.toArray());


    }

}
