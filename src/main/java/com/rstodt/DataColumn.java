package com.rstodt;

public class DataColumn {
    private DataTable table;
    private String columnName;
    private Class<?> dataType;

    public DataColumn(String columnName) {
        this.columnName = columnName;
        this.dataType = String.class; // Default to String
    }

    public DataColumn(String columnName, Class<?> dataType) {
        this.columnName = columnName;
        this.dataType = dataType;
    }

    public void setTable(DataTable table) {
        this.table = table;
    }

    public DataTable getTable() {
        return this.table;
    }

    public String getColumnName() {
        return columnName;
    }

    public void setColumnName(String columnName) {
        this.columnName = columnName;
    }

    public Class<?> getDataType() {
        return dataType;
    }

    public void setDataType(Class<?> dataType) {
        this.dataType = dataType;
    }
}
