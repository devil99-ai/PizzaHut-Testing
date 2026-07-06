package TestLayer;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import BasePackage.DriverFactory;
import UtilPackage.excelUtils;
import pomPackage.PomPizzaHutPage;
import pomPackage.pomCheckout;

public class ExcelDataProviderTest extends DriverFactory {

    PomPizzaHutPage page;

    pomCheckout checkout;
    private String name;
    private String email;
    private String phone;
    private String location;

    @BeforeTest
    @Parameters({"name", "email", "number", "location"})
    public void setTestData(String name,
                            String email,
                            String phone,
                            String location) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.location = location;
    }
    @Test(dataProvider="test1Data")
    public void orderPizza(String url){

        initializeDriver(url);

        page=new PomPizzaHutPage(driver);

        checkout=new pomCheckout(driver);

        page.enterLocation(location);

        page.clickPizzaTab();

        page.addPizza();

        page.clickDrinks();

        page.clickCheckout();

        page.enterCustomerDetails(name,phone,email);

        checkout.clickGiftCard();

        checkout.enterVoucher("12345");

        checkout.applyVoucher();

    }

    @AfterClass
    public void tearDown(){

        quitBrowser();

    }
//    @DataProvider(name="test1Data")
//	public Object[][] getData() {
//		String excelPath = "C:\\Users\\svksh\\eclipse-workspace\\Pizzahut\\excel.xlsx";
//		String sheetname= "Sheet2";
//		Object data[][]=testData(excelPath, sheetname);
//		return data;
//		
//	}
    @DataProvider(name = "test1Data")
    public Object[][] getData() {

        String excelPath = "C:\\Users\\svksh\\eclipse-workspace\\Pizzahut\\excel.xlsx";
        String sheetName = "Sheet2";

        excelUtils excel = new excelUtils(excelPath, sheetName);

        int row = excel.getRowCount();

        Object[][] data = new Object[row - 1][1];   // Only one column

        for (int i = 1; i < row; i++) {

            data[i - 1][0] = excel.getCellDataString(i, 0); // URL only

        }

        return data;
    }
	public static Object[][] testData(String excelPath, String sheetname) {
		excelUtils excel = new excelUtils(excelPath, sheetname);
		int row = excel.getRowCount();
		int col = excel.getColCount();
		Object data[][] = new Object[row-1][col];
		for(int i=1;i<row;i++) {
			for(int j =0; j<col;j++) {
				String cellData=excel.getCellDataString(i, j);
				System.out.print(cellData+" | ");
				data[i-1][j]=cellData;
			}
			System.out.println();
		}
		return data;
	}


}