import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

import java.sql.Array;
import java.sql.SQLOutput;
import java.util.List;

import Util.*;

public class LoginTests {

    static WebDriver driver;
    static Utility utility = new Utility();

    @BeforeTest
    public void InitializeTest() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
    }

    @Test
    public void Login() {

        driver.get("https://www.google.com");
        Assert.assertEquals(driver.getTitle(), "Google");
    }

    @Test
    public void LoginUsingExcelData() {
        String username = utility.GetCellData("TestData/testData.xlsx", "LoginData", 1, 0);
        String password = utility.GetCellData("TestData/testData.xlsx", "LoginData", 1, 1);
        String successMsg = utility.GetCellData("TestData/testData.xlsx", "LoginData", 1, 2);
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.partialLinkText("Form Authentication")).click();
        driver.findElement(By.xpath("//input[@id=\"username\"]")).sendKeys(username);
        driver.findElement(By.xpath("//input[@id=\"password\"]")).sendKeys(password);
        driver.findElement(By.xpath("//button[@class=\"radius\"]")).click();
        driver.navigate().refresh();

        WebElement acSuccessMsg = driver.findElement(By.xpath("//h4[@class=\"subheader\"]"));
        Assert.assertEquals(acSuccessMsg.getText(), successMsg);
    }

    @Test
    public void GetAllElements() {
        Login();
        List<WebElement> links = driver.findElements(By.tagName("a"));

        System.out.println("Total links on the page are " + links.size());
        for (int i = 1; i < links.size(); i++) {
            WebElement link = links.get(i);
            String strUrl = link.getAttribute("href");
            utility.VerifyLinks(strUrl);


        }


    }


    @Test
    public void selectTableField() {
        driver.get("https://the-internet.herokuapp.com/");
        driver.findElement(By.xpath("//a[text()='Challenging DOM']")).click();
        List<WebElement> colNames = driver.findElements(By.xpath("//thead/tr/child::*"));
        for (WebElement cm : colNames) {
            if (cm.getText().equals("Lorem")) {
                List<WebElement> colValue = driver.findElements(By.xpath("//tr/td[" +
                        (colNames.indexOf(cm) + 1) + "]"));

                for (WebElement c : colValue) {

                    if (c.getText().equals("Iuvaret3")) {
                        String delXpath = "//tr[" + (colValue.indexOf(c) + 1) + "]/td[" + colNames.size() + "]/a[2]";
                        driver.findElement(By.xpath(delXpath)).click();
                        Assert.assertTrue(driver.getCurrentUrl().contains("delete"));
                        break;
                    }
                }
                break;
            }
        }
    }


    @AfterTest
    public void CleanUpTest() {

       /* if(Utility.testConn != null) {
            Utility.testConn.disconnect();
        }
*/
        driver.close();

    }
}



