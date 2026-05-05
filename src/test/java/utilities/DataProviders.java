package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders
{
	
	//DataProvider 1
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException
	{
		
		String path=".\\testData\\Opencart_LoginData.xlsx";	//taking xl file from test data
		
		ExcelUtility xlutility= new ExcelUtility(path);	//crating object of xlutility
		
		int totalRows = xlutility.getRowCount("Sheet1");
		int totalCols = xlutility.getCellCount("Sheet1", 1);
		
		String loginData[][]= new String[totalRows][totalCols];	//created for two dimensional array which can stored 
		
		for(int i=1; i<=totalRows;i++)	//1		//read the data from xl storing in two dimensional array
		{
			for(int j=0; j<totalCols;j++)	//0		//i is row and j is col
			{
				loginData[i-1][j]=xlutility.getCellData("Sheet1", i, j);
			}
		}
		
		return loginData;		
				
	}
	
	
	//DataProvider 2

	//DataProvider 3

	//DataProvider 4


}
