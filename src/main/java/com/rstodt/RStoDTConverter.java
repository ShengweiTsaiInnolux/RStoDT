package com.rstodt;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

public class RStoDTConverter {

    /**
     * Converts a JDBC ResultSet to a DataTable.
     * @param rs The ResultSet to convert.
     * @return A DataTable containing the data from the ResultSet.
     * @throws SQLException If a database access error occurs.
     */
    public static DataTable toDataTable(ResultSet rs) throws SQLException {
        DataTable dataTable = new DataTable();
        if (rs == null) {
            return dataTable;
        }

        ResultSetMetaData metaData = rs.getMetaData();
        int columnCount = metaData.getColumnCount();

        // create columns
        for (int i = 1; i <= columnCount; i++) {
            String columnName = metaData.getColumnLabel(i); // Use Label preferably commonly
            if (columnName == null || columnName.isEmpty()) {
                columnName = metaData.getColumnName(i);
            }
            // In a real generic implementation, we might want to map SQL types to Java types here
            // For now, we use the default (mostly Object/String based on your DataColumn implementation)
            // If you updated DataColumn to have types, we could do:
            // Class<?> type = getClassFromSqlType(metaData.getColumnType(i));
            // dataTable.getColumns().Add(new DataColumn(columnName, type));
            dataTable.getColumns().Add(columnName);
        }

        // create rows
        while (rs.next()) {
            DataRow row = dataTable.newRow();
            for (int i = 1; i <= columnCount; i++) {
                String columnName = metaData.getColumnLabel(i);
                if (columnName == null || columnName.isEmpty()) {
                    columnName = metaData.getColumnName(i);
                }
                Object value = rs.getObject(i);
                row.set(columnName, value);
            }
            dataTable.getRows().Add(row);
        }

        return dataTable;
    }
}
