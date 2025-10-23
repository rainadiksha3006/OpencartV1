package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

	//DataProvider 1
	
	@DataProvider(name="LoginData") // name for every data provider should be unique
	public String [][] getData() throws IOException          //Data provider returns 2-d array always , which can be of any type -String , Object etc.
	{
		String path=".\\testData\\Opencart_LoginData.xlsx";//taking excel data file from testData (.\\ represents current project location)
		
		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for ExcelUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");	 //using the ExcelUtility object we will fetch no of rows & columns
		int totalcols=xlutil.getCellCount("Sheet1",1);
				
		String logindata[][]=new String[totalrows][totalcols];//created a new two dimension array which can store the data user and password having same no of rows & columns as in the excel data sheet
		
		for(int i=1;i<=totalrows;i++)  //1   //read the data from xl sheet storing in two dimensional array we are starting with i=1 because first row in excel is always header/column name .
		{		
			for(int j=0;j<totalcols;j++)  //0    i is rows j is col
			{
				logindata[i-1][j]= xlutil.getCellData("Sheet1",i, j);  //1,0 // here i-1 is mentioned because array index starts from 0
			}
		}
	return logindata;   //returning two dimensional array
				
	}
	
	//DataProvider 2
	@DataProvider(name="RegistrationData")
	public String [][] getRegistrationData() throws IOException
	{
		String path=".\\testData\\Opencart_RegistrationData.xlsx";

		ExcelUtility xlutil=new ExcelUtility(path);//creating an object for ExcelUtility
		
		int totalrows=xlutil.getRowCount("Sheet1");	
		int totalcols=xlutil.getCellCount("Sheet1",1);
				
		String regData[][]=new String[totalrows][totalcols];
		for(int i=1;i<=totalrows;i++)  
		{		
			for(int j=0;j<totalcols;j++)  
			{
				regData[i-1][j]= xlutil.getCellData("Sheet1",i, j); 
			}
		}

		return regData;
		
	}
	
	//DataProvider 3
	
	//DataProvider 4
}