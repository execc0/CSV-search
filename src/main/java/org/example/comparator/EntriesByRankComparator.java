package org.example.comparator;

import org.example.data.model.ColumnDataIndex;

public class EntriesByRankComparator implements Comparator {

    private final ColumnDataIndex columnData;

    public EntriesByRankComparator(ColumnDataIndex columnData) {

        this.columnData = columnData;
    }

    public int compare(int entryIndex1, int entryIndex2) {

        int entryRank1 = columnData.getQueryRank(entryIndex1);
        int entryRank2 = columnData.getQueryRank(entryIndex2);

        return Integer.compare(entryRank1, entryRank2);

    }
}
