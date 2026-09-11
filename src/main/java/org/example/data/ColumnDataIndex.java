package org.example.data;

import org.example.collection.ByteArray;
import org.example.collection.IntArray;

import java.nio.charset.StandardCharsets;

public class ColumnDataIndex {

    private final ByteArray textStorage = new ByteArray();
    private final IntArray lineIds = new IntArray();
    private final IntArray lineOffsets = new IntArray();


    public void addEntry(String columnValue, int lineId) {
        byte[] bytes = columnValue.getBytes(StandardCharsets.UTF_8);
        int offset = textStorage.size();
        for (byte b : bytes) {
            textStorage.add(b);
        }
        lineOffsets.add(offset);
        lineIds.add(lineId);
    }

    public int size() {
        return lineIds.size();
    }

    public int getLineNumber(int entryIndex) {
        return lineIds.get(entryIndex);
    }

    public int getTextSize() {
        return textStorage.size();
    }

    public int getOffset(int entryIndex) {
        return lineOffsets.get(entryIndex);
    }

    public byte getByte(int index) {
        return textStorage.get(index);
    }


}
