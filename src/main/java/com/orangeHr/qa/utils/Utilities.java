package com.orangeHr.qa.utils;

import java.io.File;
import java.io.FileInputStream;
import java.util.Date;
import java.util.Properties;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Utilities {

	public static final int IMPLICIT_WAIT_TIME = 10; // use capital letters for variable while using final keyword
	public static final int PAGE_LOAD_TIME = 20;
	
	public static Properties loadProperties(String filePath) {
		Properties prop = new Properties();
		//get path of the file
		File file = new File(System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\" + filePath); 
		try {
			FileInputStream fis = new FileInputStream(file);
			prop.load(fis);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return prop;
	}

	public static String generateRandom() {
		Date date = new Date();
		String timeStamp = date.toString().replace(" ", "_").replace(":", "_");
		return "User_" + timeStamp;
	}

	// Data Provider Using Excel Sheet
	public static Object[][] getTestDataFromExcelSheet(String sheetName) {
		// steps to load excel sheet from maven repository
//	1. "Apache POI Common" from org.apache.poi >> poi
//	2. "Apache POI API Based On OPC and OOXML Schemas" from org.apache.poi >> poi-ooxml
//	3. "poi-ooxml-schemas" from org. apache.poi >> poi-ooxml-schemas

		XSSFWorkbook workBook = null;

		File filePath = new File(
				System.getProperty("user.dir") + "\\src\\main\\java\\com\\orangeHr\\qa\\testData\\AdminData.xlsx"); 
		// change filePath for different excel sheet 

		try {
			FileInputStream fis = new FileInputStream(filePath);
			workBook = new XSSFWorkbook(fis); // Opened excel workbook
		} catch (Exception e) {
			e.printStackTrace();
		}
		XSSFSheet sheet = workBook.getSheet(sheetName); // Opened excel sheet using sheet name

		int rows = sheet.getLastRowNum(); // number of rows
		int columns = sheet.getRow(0).getLastCellNum(); // number of columns

		System.out.println("Number of rows : " + rows);
		System.out.println("Number of columns : " + columns);

		Object[][] data = new Object[rows][columns];

		for (int i = 0; i < rows; i++) {
			XSSFRow row = sheet.getRow(i + 1); // in 2nd row as 1st row has headers
			for (int j = 0; j < columns; j++) {
				XSSFCell cell = row.getCell(j); // we are accessing each cell
				CellType cellType = cell.getCellType(); // it identifies the datatype of cell value

				switch (cellType) {
				case STRING:
					data[i][j] = cell.getStringCellValue();
					break;
				case NUMERIC:
					data[i][j] = Integer.toString((int) cell.getNumericCellValue()); // syntax to convert numeric to
																						// string type
					break;
				case BOOLEAN:
					data[i][j] = cell.getBooleanCellValue();
					break;
				case BLANK:
					data[i][j] = "";
					break;
				default:
					data[i][j] = "";
				}
			}
		}
		return data;

	}

}
