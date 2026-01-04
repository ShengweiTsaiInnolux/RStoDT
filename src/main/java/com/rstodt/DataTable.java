package com.rstodt;

import java.util.stream.Collector;
import java.util.stream.Stream;
import java.util.function.Predicate;

public class DataTable {
    private String tableName;
    private DataColumnCollection columns;
    private DataRowCollection rows;

    public DataTable() {
        this("Table1");
    }

    public DataTable(String tableName) {
        this.tableName = tableName;
        this.columns = new DataColumnCollection(this);
        this.rows = new DataRowCollection(this);
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public DataColumnCollection getColumns() {
        return columns;
    }

    public DataRowCollection getRows() {
        return rows;
    }

    public DataRow newRow() {
        return new DataRow(this);
    }

    // ========== Added methods for compatibility with pasted code ==========

    // Manually added to match case sensitive/insensitive logic if needed
    // Assuming DataRow has set/get that handles case insensitivity or direct access
    public void setValue(int rowIndex, int columnIndex, Object value) {
        this.rows.get(rowIndex).set(columnIndex, value);
    }

    public void setValue(int rowIndex, String columnName, Object value) {
        this.rows.get(rowIndex).set(columnName, value);
    }

    public Object getValue(int rowIndex, int columnIndex) {
        return this.rows.get(rowIndex).get(columnIndex);
    }

    public Object getValue(int rowIndex, String columnName) {
        return this.rows.get(rowIndex).get(columnName);
    }

    // ========== Stream API Support ==========

    public Stream<DataRow> stream() {
        return this.rows.stream();
    }

    public Stream<DataRow> parallelStream() {
        return this.rows.parallelStream();
    }

    public static Collector<DataRow, ?, DataTable> toDataTable() {
        return Collector.of(
            DataTable::new,
            DataTable::addRowToCollector,
            DataTable::combineDataTables,
            DataTable::finishDataTable
        );
    }

    public static Collector<DataRow, ?, DataTable> toDataTable(String tableName) {
        return Collector.of(
            () -> new DataTable(tableName),
            DataTable::addRowToCollector,
            DataTable::combineDataTables,
            DataTable::finishDataTable
        );
    }

    private static void addRowToCollector(DataTable table, DataRow row) {
        if (table.getRows().Count() == 0 && row.getTable() != null) {
            copyColumnStructure(table, row.getTable());
        }
        DataRow newRow = table.newRow();
        copyRowData(newRow, row);
        table.getRows().Add(newRow);
    }

    private static DataTable combineDataTables(DataTable table1, DataTable table2) {
        for (int i = 0; i < table2.getRows().Count(); i++) {
            DataRow sourceRow = table2.getRows().get(i);
            DataRow newRow = table1.newRow();
            copyRowData(newRow, sourceRow);
            table1.getRows().Add(newRow);
        }
        return table1;
    }

    private static DataTable finishDataTable(DataTable table) {
        return table;
    }

    private static void copyColumnStructure(DataTable targetTable, DataTable sourceTable) {
        for (int i = 0; i < sourceTable.getColumns().size(); i++) {
            DataColumn sourceColumn = sourceTable.getColumns().get(i);
            targetTable.getColumns().Add(sourceColumn.getColumnName());
            // If DataColumn had type info, copy it here
        }
    }

    private static void copyRowData(DataRow targetRow, DataRow sourceRow) {
        DataTable sourceTable = sourceRow.getTable();
        if (sourceTable != null) {
            for (int i = 0; i < sourceTable.getColumns().size(); i++) {
                DataColumn column = sourceTable.getColumns().get(i);
                String columnName = column.getColumnName();
                Object value = sourceRow.get(columnName);
                targetRow.set(columnName, value);
            }
        }
    }

    // ========== Convenience Methods ==========

    public DataTable filter(Predicate<DataRow> predicate) {
        return this.stream()
            .filter(predicate)
            .collect(toDataTable(this.tableName));
    }

    public boolean anyMatch(Predicate<DataRow> predicate) {
        return this.stream().anyMatch(predicate);
    }

    public boolean allMatch(Predicate<DataRow> predicate) {
        return this.stream().allMatch(predicate);
    }

    public long count(Predicate<DataRow> predicate) {
        return this.stream().filter(predicate).count();
    }

    public DataRow findFirst(Predicate<DataRow> predicate) {
        return this.stream()
            .filter(predicate)
            .findFirst()
            .orElse(null);
    }
}
