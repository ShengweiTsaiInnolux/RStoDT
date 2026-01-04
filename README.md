# RStoDT - JDBC ResultSet to DataTable

[English](#english) | [中文 (Traditional Chinese)](#chinese)

---

<a name="english"></a>
## 🇬🇧 English Description

**RStoDT** is a lightweight Java library designed to provide a data structure similar to the .NET `DataTable`. It supports direct conversion from JDBC `ResultSet` to `DataTable`, simplifying database operations and data flow processing.

This project supports the Java 8+ Stream API, making data filtering and processing more intuitive.

### Features

*   **DataTable Structure**: Complete implementation of `DataTable`, `DataColumn`, and `DataRow`.
*   **JDBC Integration**: Provides `RStoDTConverter` to convert SQL query results (`ResultSet`) into objects.
*   **Stream API Support**: Supports `filter`, `map`, and `collect` operations. Stream results can be collected back into a `DataTable`.
*   **Gradle Project**: Standard Gradle architecture for easy integration and dependency management.

### Quick Start

#### 1. Installation

Clone this project and import it into your IDE (IntelliJ IDEA / Eclipse / VS Code).

```bash
git clone https://github.com/your-repo/RStoDT.git
```

#### 2. Basic Usage

Create a table and add data:

```java
import com.rstodt.*;

// Create Table
DataTable table = new DataTable("Employees");

// Define Columns
table.getColumns().Add("ID");
table.getColumns().Add("Name");
table.getColumns().Add("Department");

// Add Rows
DataRow row = table.newRow();
row.set("ID", 101);
row.set("Name", "Alice");
row.set("Department", "IT");
table.getRows().Add(row);

// Read Data
System.out.println(table.getRows().get(0).get("Name")); // Output: Alice
```

#### 3. ResultSet Conversion

Convert directly from database query results:

```java
import java.sql.*;
import com.rstodt.RStoDTConverter;
import com.rstodt.DataTable;

// Assuming you have a Connection conn
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM Employees");

// Convert to DataTable
DataTable dt = RStoDTConverter.toDataTable(rs);

// Direct Operation
System.out.println("Rows count: " + dt.getRows().Count());
```

#### 4. Advanced Stream Operations

Use Stream API to filter and generate a new table:

```java
// Filter IT Department employees
DataTable itEmployees = dt.filter(row -> 
    "IT".equalsIgnoreCase((String)row.get("Department"))
);

// Or use standard Stream
long count = dt.stream()
    .filter(row -> (int)row.get("Age") > 30)
    .count();
```

### Project Structure

```
RStoDT/
├── src/main/java/com/rstodt/
│   ├── DataTable.java          # Core Table Class (Supports Stream)
│   ├── DataRow.java            # Data Row
│   ├── DataColumn.java         # Column Definition
│   └── RStoDTConverter.java    # ResultSet Converter Tool
├── src/test/java/com/rstodt/
│   └── RStoDTConverterTest.java # Unit Tests
└── build.gradle                # Gradle Configuration
```

### Requirements

*   Java 8+
*   Gradle
*   JUnit 5 (For Testing)
*   Mockito (For Testing)

### License

MIT License

---

<a name="chinese"></a>
## 🇹🇼 中文說明 (Chinese)

**RStoDT** 是一個輕量級的 Java 函式庫，旨在提供類似 .NET `DataTable` 的資料結構，並支援將 JDBC `ResultSet` 直接轉換為 `DataTable`，方便資料庫操作與資料流處理。

此專案支援 Java 8+ 的 Stream API，讓資料篩選與處理更加直覺。

### 功能特色

*   **DataTable 結構**：完整的 `DataTable`、`DataColumn`、`DataRow` 實作。
*   **JDBC 整合**：提供 `RStoDTConverter` 將 SQL 查詢結果 (`ResultSet`) 轉為物件。
*   **Stream API 支援**：支援 `filter`、`map`、`collect` 等操作，並可將 Stream 結果重新收集回 `DataTable`。
*   **Gradle 專案**：標準 Gradle 架構，易於整合與相依性管理。

### 快速開始

#### 1. 安裝與匯入

將此專案 Clone 下來並匯入您的 IDE (IntelliJ IDEA / Eclipse / VS Code)。

```bash
git clone https://github.com/your-repo/RStoDT.git
```

#### 2. 基本使用

建立表格並新增資料：

```java
import com.rstodt.*;

// 建立表格
DataTable table = new DataTable("Employees");

// 定義欄位
table.getColumns().Add("ID");
table.getColumns().Add("Name");
table.getColumns().Add("Department");

// 新增列
DataRow row = table.newRow();
row.set("ID", 101);
row.set("Name", "Alice");
row.set("Department", "IT");
table.getRows().Add(row);

// 讀取資料
System.out.println(table.getRows().get(0).get("Name")); // Output: Alice
```

#### 3. ResultSet 轉換

從資料庫查詢結果直接轉換：

```java
import java.sql.*;
import com.rstodt.RStoDTConverter;
import com.rstodt.DataTable;

// 假設已有 Connection conn
Statement stmt = conn.createStatement();
ResultSet rs = stmt.executeQuery("SELECT * FROM Employees");

// 轉換為 DataTable
DataTable dt = RStoDTConverter.toDataTable(rs);

// 直接操作
System.out.println("Rows count: " + dt.getRows().Count());
```

#### 4. 進階 Stream 操作

使用 Stream API 進行篩選並產生新表格：

```java
// 篩選 IT 部門的員工
DataTable itEmployees = dt.filter(row -> 
    "IT".equalsIgnoreCase((String)row.get("Department"))
);

// 或者使用標準 Stream
long count = dt.stream()
    .filter(row -> (int)row.get("Age") > 30)
    .count();
```

### 專案結構

```
RStoDT/
├── src/main/java/com/rstodt/
│   ├── DataTable.java          # 核心表格類別 (支援 Stream)
│   ├── DataRow.java            # 資料列
│   ├── DataColumn.java         # 欄位定義
│   └── RStoDTConverter.java    # ResultSet 轉換工具
├── src/test/java/com/rstodt/
│   └── RStoDTConverterTest.java # 單元測試
└── build.gradle                # Gradle 設定
```

### 開發環境

*   Java 8+
*   Gradle
*   JUnit 5 (測試用)
*   Mockito (測試用)

### 授權

MIT License
