package com.rstodt;

import java.util.ArrayList;

public class DataColumnCollection extends ArrayList<DataColumn> {
    private static final long serialVersionUID = 1L;
    private DataTable table;

    public DataColumnCollection(DataTable table) {
        this.table = table;
    }

    public DataTable getTable() {
        return this.table;
    }

    public void Add(DataColumn column) {
        column.setTable(this.table);
        this.add(column);
    }

    public DataColumn Add(String columnName) {
        DataColumn column = new DataColumn(columnName);
        column.setTable(this.table);
        this.add(column);
        return column;
    }

    public DataColumn get(String columnName) {
        for (DataColumn dataColumn : this) {
            if (dataColumn.getColumnName().equalsIgnoreCase(columnName)) {
                return dataColumn;
            }
        }
        return null;
    }
}
