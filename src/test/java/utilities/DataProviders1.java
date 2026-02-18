	package utilities;

	import java.io.IOException;

	import org.testng.annotations.DataProvider;

	public class DataProviders1 {

	    @DataProvider(name = "LoginData")
	    public String[][] getData() throws IOException {

	        // Excel file path
	        String path = System.getProperty("user.dir")
	                + "/testData/Opencart_LoginData.xlsx";

	        ExcelUtility xlutil = new ExcelUtility(path);

	        // Get total rows (excluding header row)
	        int totalrows = xlutil.getRowCount("Sheet1");

	        // We KNOW Excel has 3 columns: username, password, result
	        int totalcols = 3;

	        String[][] logindata = new String[totalrows][totalcols];

	        // Start from row 1 (row 0 is header)
	        for (int i = 1; i <= totalrows; i++) {
	            for (int j = 0; j < totalcols; j++) {
	                logindata[i - 1][j] = xlutil.getCellData("Sheet1", i, j);
	            }
	        }

	        return logindata;
	   }
}
