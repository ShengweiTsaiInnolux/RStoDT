package com.rstodt;

import java.util.ArrayList;
import java.util.stream.Stream;

public class DataRowCollection extends ArrayList<DataRow> {
    private static final long serialVersionUID = 1L;
    private DataTable table;

    public DataRowCollection(DataTable table) {
        this.table = table;
    }

    public DataTable getTable() {
        return this.table;
    }

    public int Count() {
        return this.size();
    }

    public void Add(DataRow row) {
        this.add(row);
    }

    @Override
    public Stream<DataRow> stream() {
        return super.stream();
    }

    @Override
    public Stream<DataRow> parallelStream() {
        return super.parallelStream();
    }
}
