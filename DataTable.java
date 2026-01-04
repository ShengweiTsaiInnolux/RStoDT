

import java.util.ArrayList;

import java.util.stream.Stream;

import java.util.stream.Collector;

import java.util.function.Predicate;

public class DataTable

{

/**

* 保存DataRow的集合，在DataTable初始化時，便會建立

*/

public DataRowCollection Rows;

/**

* 保存DataColumn的集合，在DataTable初始化時，便會建立

*/

public DataColumnCollection Columns;

/**

* DataTable的名稱，沒什麼用到

*/

public String TableName;

/**

* 初始化DataTable，並建立DataColumnCollection，DataRowCollection

*/

public DataTable() {

this.Columns = new DataColumnCollection(this);

this.Rows = new DataRowCollection(this);

}

/**

* 除了初始化DataTable， 可以指定DataTable的名字(沒什麼意義)

* @param tableName DataTable的名字

*/

public DataTable(String tableName) {

this();

this.TableName = tableName;

}

/**

* 由此DataTable物件來建立一個DataRow物件

* @return DataRow

*/

public DataRow NewRow() {

DataRow row = new DataRow(this);//DataRow為呼叫此方法DataTable的成員

return row;

}

/**

* 把DataTable當做二維陣列，給列索引和行索引，設定值的方法

* <br/>(發佈者自行寫的方法)

* @param rowIndex 列索引(從0算起)

* @param columnIndex 行索引(從0算起)

* @param value 要給的值

*/

public void setValue(int rowIndex, int columnIndex, Object value) {

this.Rows.get(rowIndex).setValue(columnIndex, value);

}

/**

* 把DataTable當做二維陣列，給列索引和行名稱，設定值的方法

* <br/>(發佈者自行寫的方法)

* @param rowIndex 列索引(從0算起)

* @param columnName 行名稱

* @param value 要給的值

*/

public void setValue(int rowIndex, String columnName, Object value) {

this.Rows.get(rowIndex).setValue(columnName.toLowerCase(), value);

}

/**

* 把DataTable當做二維陣列，給列索引和行索引，取得值的方法

* <br/>(發佈者自行寫的方法)

* @param rowIndex 列索引(從0算起)

* @param columnIndex 行索引(從0算起)

* @return 回傳該位置的值

*/

public Object getValue(int rowIndex, int columnIndex) {

return this.Rows.get(rowIndex).getValue(columnIndex);

}

/**

* 把DataTable當做二維陣列，給列索引和行名稱，取得值的方法

* <br/>(發佈者自行寫的方法)

* @param rowIndex 列索引(從0算起)

* @param columnName 行名稱

* @return 回傳該位置的值

*/

public Object getValue(int rowIndex, String columnName) {

return this.Rows.get(rowIndex).getValue(columnName.toLowerCase());

}

// ========== 新增的 Stream API 支援 ==========

/**

* 返回 DataRow 的 Stream，支援 Stream API 操作

* @return Stream<DataRow>

*/

public Stream<DataRow> stream() {

return this.Rows.stream();

}

/**

* 返回並行 Stream

* @return Stream<DataRow>

*/

public Stream<DataRow> parallelStream() {

return this.Rows.parallelStream();

}

/**

* 創建一個收集器，將 Stream<DataRow> 收集回 DataTable

* @return Collector<DataRow, ?, DataTable>

*/

public static Collector<DataRow, ?, DataTable> toDataTable() {

return Collector.of(

DataTable::new, // supplier: 創建新的 DataTable

DataTable::addRowToCollector, // accumulator: 添加 DataRow

DataTable::combineDataTables, // combiner: 合併兩個 DataTable

DataTable::finishDataTable // finisher: 完成收集

);

}

/**

* 創建一個收集器，將 Stream<DataRow> 收集回指定名稱的 DataTable

* @param tableName 表格名稱

* @return Collector<DataRow, ?, DataTable>

*/

public static Collector<DataRow, ?, DataTable> toDataTable(String tableName) {

return Collector.of(

() -> new DataTable(tableName), // supplier: 創建指定名稱的 DataTable

DataTable::addRowToCollector, // accumulator: 添加 DataRow

DataTable::combineDataTables, // combiner: 合併兩個 DataTable

DataTable::finishDataTable // finisher: 完成收集

);

}

// ========== 收集器輔助方法 ==========

/**

* 收集器的累加器方法

*/

private static void addRowToCollector(DataTable table, DataRow row) {

// 如果是第一行，需要複製列結構

if (table.Rows.size() == 0 && row.getTable() != null) {

copyColumnStructure(table, row.getTable());

}

// 創建新的 DataRow 並複製數據

DataRow newRow = table.NewRow();

copyRowData(newRow, row);

table.Rows.add(newRow);

}

/**

* 收集器的合併方法

*/

private static DataTable combineDataTables(DataTable table1, DataTable table2) {

// 將 table2 的所有行添加到 table1

for (int i = 0; i < table2.Rows.size(); i++) {

DataRow sourceRow = table2.Rows.get(i);

DataRow newRow = table1.NewRow();

copyRowData(newRow, sourceRow);

table1.Rows.add(newRow);

}

return table1;

}

/**

* 收集器的完成方法

*/

private static DataTable finishDataTable(DataTable table) {

return table; // 直接返回，不需要額外處理

}

/**

* 複製列結構

*/

private static void copyColumnStructure(DataTable targetTable, DataTable sourceTable) {

for (int i = 0; i < sourceTable.Columns.size(); i++) {

DataColumn sourceColumn = sourceTable.Columns.get(i);

// 假設 DataColumn 有這些屬性，根據實際情況調整

DataColumn newColumn = new DataColumn(sourceColumn.ColumnName);

// 如果有 DataType 屬性的話

// newColumn.DataType = sourceColumn.DataType;

targetTable.Columns.add(newColumn);

}

}

/**

* 複製行數據

*/

private static void copyRowData(DataRow targetRow, DataRow sourceRow) {

DataTable sourceTable = sourceRow.getTable();

if (sourceTable != null) {

for (int i = 0; i < sourceTable.Columns.size(); i++) {

DataColumn column = sourceTable.Columns.get(i);

String columnName = column.ColumnName;

Object value = sourceRow.getValue(columnName);

targetRow.setValue(columnName, value);

}

}

}

// ========== 便利方法 ==========

/**

* 過濾 DataTable

* @param predicate 過濾條件

* @return 新的 DataTable

*/

public DataTable filter(Predicate<DataRow> predicate) {

return this.stream()

.filter(predicate)

.collect(toDataTable(this.TableName));

}

/**

* 檢查是否有任何行滿足條件

* @param predicate 條件

* @return boolean

*/

public boolean anyMatch(Predicate<DataRow> predicate) {

return this.stream().anyMatch(predicate);

}

/**

* 檢查是否所有行都滿足條件

* @param predicate 條件

* @return boolean

*/

public boolean allMatch(Predicate<DataRow> predicate) {

return this.stream().allMatch(predicate);

}

/**

* 計算滿足條件的行數

* @param predicate 條件

* @return long

*/

public long count(Predicate<DataRow> predicate) {

return this.stream().filter(predicate).count();

}

/**

* 獲取第一個滿足條件的行

* @param predicate 條件

* @return DataRow 或 null

*/

public DataRow findFirst(Predicate<DataRow> predicate) {

return this.stream()

.filter(predicate)

.findFirst()

.orElse(null);

}

}