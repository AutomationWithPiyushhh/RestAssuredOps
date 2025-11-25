package api.utilities;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	FileInputStream fi;
	FileOutputStream fo;
	Workbook wb;
	Sheet sh;
	Row row;
	Cell cell;
	String path;
	
	public ExcelUtility(String path){
		this.path = path;
	}
	
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException {
		fi = new FileInputStream(path);
		wb = WorkbookFactory.create(fi);
		sh = wb.getSheet(sheetName);
		int count = sh.getLastRowNum();
		wb.close();
		fi.close();
		return count;
	}

	public int getCellCount(String sheetName, int rowNum) throws EncryptedDocumentException, IOException {
		fi = new FileInputStream(path);
		wb = WorkbookFactory.create(fi);
		sh = wb.getSheet(sheetName);
		row = sh.getRow(rowNum);
		int count = row.getLastCellNum();
		wb.close();
		fi.close();
		return count;
	}
	

	public String getCellData(String sheetName, int rowNum, int cellNum) throws EncryptedDocumentException, IOException {
		fi = new FileInputStream(path);
		wb = WorkbookFactory.create(fi);
		sh = wb.getSheet(sheetName);
		row = sh.getRow(rowNum);

		cell = row.getCell(cellNum);
		String data = cell.getStringCellValue();
		wb.close();
		fi.close();

		return data;
	}
}
