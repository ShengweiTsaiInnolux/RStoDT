package com.rstodt;

public class Main {
    public static void main(String[] args) {
        System.out.println("Initializing DataTable...");
        DataTable table = new DataTable("Employees");
        
        System.out.println("Adding Columns...");
        table.getColumns().Add("ID");
        table.getColumns().Add("Name");
        
        System.out.println("Adding Row...");
        DataRow row = table.newRow();
        row.set("ID", 1);
        row.set("Name", "Alice");
        table.getRows().Add(row);
        
        System.out.println("Verifying Data...");
        DataRow retrievedRow = table.getRows().get(0);
        System.out.println("ID: " + retrievedRow.get("ID"));
        System.out.println("Name: " + retrievedRow.get("Name"));
        
        if (table.getColumns().size() == 2 && table.getRows().Count() == 1) {
             System.out.println("SUCCESS: DataTable structure working as expected.");
        } else {
             System.out.println("FAILURE: Counts do not match.");
        }
    }
}
