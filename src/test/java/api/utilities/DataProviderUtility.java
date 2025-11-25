package api.utilities;

import java.io.IOException;

import javax.annotation.processing.RoundEnvironment;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

public class DataProviderUtility {
	@DataProvider(name = "Data")
	public Object[][] getAllData() throws EncryptedDocumentException, IOException {

	    String path = "./resources/testData.xlsx";
	    ExcelUtility xlUtil = new ExcelUtility(path);

	    int totalRows = xlUtil.getRowCount("Sheet1"); 
	    int totalCols = xlUtil.getCellCount("Sheet1", 0); 

	    Object[][] data = new Object[totalRows][totalCols];

	    for (int i = 1; i <= totalRows; i++) {  
	        for (int j = 0; j < totalCols; j++) {
	            data[i - 1][j] = xlUtil.getCellData("Sheet1", i, j);
	        }
	    }
	    return data;
	}


	
	@DataProvider(name = "Usernames")
	public String[] getUsernames() throws EncryptedDocumentException, IOException {
		String path = "./resources/testData.xlsx";
		ExcelUtility xlUtil = new ExcelUtility(path);

		int rowNum = xlUtil.getRowCount("Sheet1");

		String[] apiData = new String[rowNum - 1];
		for (int i = 1; i < rowNum; i++) {
			apiData[i-1] = xlUtil.getCellData("Sheet1", i , 1);
		}
		
		return apiData;
	}
}
