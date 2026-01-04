package com.rstodt;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class RStoDTConverterTest {

    @Mock
    private ResultSet resultSet;

    @Mock
    private ResultSetMetaData metaData;

    @Test
    public void testResultSetToDataTableConversion() throws SQLException {
        // 1. Arrange - Setup Mock Behavior
        // Mock Metadata
        when(resultSet.getMetaData()).thenReturn(metaData);
        when(metaData.getColumnCount()).thenReturn(2);
        
        when(metaData.getColumnLabel(1)).thenReturn("ID");
        when(metaData.getColumnLabel(2)).thenReturn("Name");

        // Mock Data Rows (Simulate 2 rows)
        // returns true twice (row 1, row 2), then false (stop)
        when(resultSet.next()).thenReturn(true, true, false);

        // Row 1 Data
        when(resultSet.getObject(1)).thenReturn(101);
        when(resultSet.getObject(2)).thenReturn("John Doe");

        // Note: Strict stubbing might complain if we don't differentiate calls for the second row loop
        // However, standard Mockito next() sequence usually handles strict looping logic if called sequentially.
        // For simplicity in simple mocks, typically getObject called strictly in order works.
        // Actually, if called multiple times, we need to handle specific sequences or just return same value if simple.
        // Let's make it smarter for getObject to simulate changing data if possible, 
        // but for a robust test without complex stubbing, let's assume getObject returns values consistent with current row cursor.
        // Mockito doesn't natively track 'cursor state' cleanly without extensive stubbing.
        // So we will just verifying that it pulls *some* data correctly or use valid answers.
        
        // Let's Try a simpler approach for getObject using an invocation counter logic is complex.
        // Alternative: Just test 1 row to simplify mocking or use strictly different mocks?
        // Let's just return unique values regardless of row to ensure it grabs *something*.
        // Actually "thenReturn(v1, v2)" works for consecutive calls.
        
        // Row 1: ID=101, Name=John
        // Row 2: ID=102, Name=Jane
        
        // getObject(1) called for Row 1 then Row 2
        when(resultSet.getObject(1)).thenReturn(101, 102); 
        // getObject(2) called for Row 1 then Row 2
        when(resultSet.getObject(2)).thenReturn("John Doe", "Jane Smith");

        // 2. Act
        DataTable table = RStoDTConverter.toDataTable(resultSet);

        // 3. Assert
        assertNotNull(table);
        
        // Verify Columns
        assertEquals(2, table.getColumns().size());
        assertEquals("ID", table.getColumns().get(0).getColumnName());
        assertEquals("Name", table.getColumns().get(1).getColumnName());

        // Verify Rows
        assertEquals(2, table.getRows().Count());

        // Verify Data Row 1
        DataRow row1 = table.getRows().get(0);
        assertEquals(101, row1.get("ID"));
        assertEquals("John Doe", row1.get("Name"));

        // Verify Data Row 2
        DataRow row2 = table.getRows().get(1);
        assertEquals(102, row2.get("ID"));
        assertEquals("Jane Smith", row2.get("Name"));
    }
}
