package org.example.json;

import org.example.data.model.SearchDataIndex;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class JsonResultWriter {



    public static void writeJson(SearchDataIndex searchData, Path path, int[][] resultIDs,
                          long initTime, long[] timestamps) throws IOException {

        String json = buildJson(searchData, resultIDs, initTime, timestamps);
        if (path.getParent() != null) Files.createDirectories(path.getParent());

        try (BufferedWriter writer = Files.newBufferedWriter(path, StandardCharsets.UTF_8)) {
            writer.write(json);
        }

    }

    private static String buildJson(SearchDataIndex searchData, int[][] resultIDs, long initTime, long[] timestamps) {

        StringBuilder builder = new StringBuilder();

        builder.append("{\"initTime\": ").append(initTime).append(", ").append("\"result\":[");
        for (int i = 0; i<searchData.getLinesCount(); i++) {

            int start = searchData.getLineOffset(i);
            int end = findQueryEndByteIndex(i, searchData);
            String query = new String(Arrays.copyOfRange(searchData.getAllBytes(), start, end));
            query = queryReplaceSpecials(query);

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

    private static int findQueryEndByteIndex(int queryIndex, SearchDataIndex searchData) {
        int end;
        if (queryIndex+1 == searchData.getLinesCount()) {
            end = searchData.getTextSize();
        } else {
            end = searchData.getLineOffset(queryIndex+1);
        }
        return end;
    }

    private static String queryReplaceSpecials(String query) {
        query = query.replace("\\", "\\\\");
        query = query.replace("\"", "\\\"");
        return query;
    }

}
