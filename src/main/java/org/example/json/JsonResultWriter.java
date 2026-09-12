package org.example.json;

import org.example.data.model.SearchDataIndex;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class JsonResultWriter {

    private final SearchDataIndex searchData;

    public JsonResultWriter(SearchDataIndex searchData) {
        this.searchData = searchData;
    }

    public void writeJson(Path path, int[][] resultIDs, long initTime, long[] timestamps) throws IOException {


        String json = buildJson(resultIDs, initTime, timestamps);

        if (path.getParent() != null) Files.createDirectories(path.getParent());
        Files.write(path, json.getBytes(StandardCharsets.UTF_8));


    }

    private String buildJson(int[][] resultIDs, long initTime, long[] timestamps) {

        StringBuilder builder = new StringBuilder();

        builder.append("{\"initTime\": ").append(initTime).append(", ").append("\"result\":[");
        for (int i = 0; i<searchData.getLinesCount(); i++) {

            int start = searchData.getLineOffset(i);
            int end;
            if (i+1 == searchData.getLinesCount()) {
                end = searchData.getTextSize();
            } else {
                end = searchData.getLineOffset(i+1);
            }

            String query = new String(Arrays.copyOfRange(searchData.getAllBytes(), start, end));

            query = query.replace("\"", "\\\"");
            query = query.replace("\\", "\\\\");


            builder.append("{\"search\": ").append("\"").append(query).append("\", ").append("\"result\": [");

            for (int j = 0; j < resultIDs[i].length; j++) {
                builder.append(resultIDs[i][j]);
                if (j+1 != resultIDs[i].length) {
                    builder.append(", ");
                }
            }

            builder.append("], ").append("\"time\": ").append(timestamps[i]).append("}");
            if (i+1 != searchData.getLinesCount()) {
                builder.append(", ");
            }
        }
        builder.append("]}");

        return builder.toString();

    }

}
