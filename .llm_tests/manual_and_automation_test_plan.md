**Test Plan for Migrated Java Project**
=====================================

### Unit Test Inventory

| Class/Function | Description | Assert |
| --- | --- | --- |
| `DisableCellFormatXLS` | Annotation validation | `value()` returns `true` or `false` |
| `ExcelCell` | Annotation validation | `value()` returns column index, `mandatoryHeader()` and `mandatoryCell()` return `true` or `false` |
| `ExcelParser` | Excel file parsing | Correctly parses Excel file, throws exception on error |
| `ExcelBinder` | Excel data binding | Correctly binds Excel data to Java object |

### Automated Test Plan

#### Integration/API Checks

* Verify Apache POI dependencies are correctly loaded
* Verify Excel file parsing and binding functionality

#### Regression Suite

* Test `DisableCellFormatXLS` annotation with different values
* Test `ExcelCell` annotation with different values
* Test `ExcelParser` with different Excel file formats (XLS, XLSX)
* Test `ExcelBinder` with different Java object types

### Manual Test Cases

#### Top User Flows

1. **Excel File Parsing**
	* Steps:
		1. Create an Excel file with sample data
		2. Use `ExcelParser` to parse the Excel file
		3. Verify that the parsed data is correct
	* Expected Result: Parsed data is correct and matches the Excel file
2. **Excel Data Binding**
	* Steps:
		1. Create a Java object with `ExcelCell` annotations
		2. Use `ExcelBinder` to bind the Excel data to the Java object
		3. Verify that the bound data is correct
	* Expected Result: Bound data is correct and matches the Excel file
3. **Disable Cell Format**
	* Steps:
		1. Create an Excel file with sample data
		2. Use `DisableCellFormatXLS` annotation on a Java field
		3. Use `ExcelParser` to parse the Excel file
		4. Verify that the cell format is disabled
	* Expected Result: Cell format is disabled and matches the annotation

### Version-Migration Focus

* Tests likely to break due to dependency/runtime version changes:
	+ Apache POI dependencies (e.g. `org.apache.poi.poi`, `org.apache.poi.ooxml`)
	+ Java XML module (`java.xml`)
	+ Java Collections module (`org.apache.commons.collections4`)
	+ Java Reflection API (used by `ExcelCell` annotation)