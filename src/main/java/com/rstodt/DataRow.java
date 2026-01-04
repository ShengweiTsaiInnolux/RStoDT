package com.rstodt;

import java.util.LinkedHashMap;
import java.util.Map;

public class DataRow {
    private DataTable table;
    private Map<String, Object> data;

    public DataRow(DataTable table) {
        this.table = table;
        this.data = new LinkedHashMap<>();
        // Initialize with nulls for existing columns
        for (DataColumn col : table.getColumns()) {
            data.put(col.getColumnName().toLowerCase(), null);
        }
    }

    public DataTable getTable() {
        return table;
    }

    public Object get(String columnName) {
        return data.get(columnName.toLowerCase());
    }

    public Object get(int columnIndex) {
        if (table != null && columnIndex >= 0 && columnIndex < table.getColumns().size()) {
            String name = table.getColumns().get(columnIndex).getColumnName();
            return data.get(name.toLowerCase());
        }
        throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
    }

    public void set(String columnName, Object value) {
        String key = columnName.toLowerCase();
        if (table.getColumns().get(columnName) == null) {
             throw new IllegalArgumentException("Column " + columnName + " excludes from table.");
        }
        data.put(key, value);
    }
    
    public void set(int columnIndex, Object value) {
        if (table != null && columnIndex >= 0 && columnIndex < table.getColumns().size()) {
            String name = table.getColumns().get(columnIndex).getColumnName();
            set(name, value);
        } else {
             throw new IndexOutOfBoundsException("Column index out of bounds: " + columnIndex);
        }
    }
}
