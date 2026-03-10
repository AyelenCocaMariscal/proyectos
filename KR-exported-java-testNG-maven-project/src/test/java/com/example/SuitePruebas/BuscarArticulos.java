package com.example.SuitePruebas;

import java.util.regex.Pattern;
import java.util.concurrent.TimeUnit;
import org.testng.annotations.*;
import static org.testng.Assert.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.io.File;
import org.apache.commons.io.FileUtils;

public class BuscarArticulos {
  private WebDriver driver;
  private String baseUrl;
  private boolean acceptNextAlert = true;
  private StringBuffer verificationErrors = new StringBuffer();
  private JavascriptExecutor js;

  @BeforeClass(alwaysRun = true)
  public void setUp() throws Exception {
    System.setProperty("webdriver.chrome.driver", "");
    driver = new ChromeDriver();
    baseUrl = "https://www.google.com/";
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
    js = (JavascriptExecutor) driver;
  }

  @Test
  public void testBuscarArticulos() throws Exception {
    driver.get("https://shop.geekqa.net/litecart/public_html/");
    try {
      assertTrue(driver.findElement(By.name("query")).isDisplayed());
    } catch (Error e) {
      verificationErrors.append(e.toString());
    }
    driver.findElement(By.name("query")).clear();
    driver.findElement(By.name("query")).sendKeys("police dog");
    driver.findElement(By.name("search_form")).submit();
    driver.findElement(By.xpath("//img[@alt='Police dog']")).click();
    driver.findElement(By.xpath("//article[@id='box-product']/div/div/div/div[2]/h1")).click();
    try {
      assertEquals(driver.findElement(By.xpath("//article[@id='box-product']/div/div/div/div[2]/h1")).getText(), "Police dog");
    } catch (Error e) {
      verificationErrors.append(e.toString());
    }
    driver.findElement(By.xpath("//img[@alt='Geek Toys Store']")).click();
    driver.findElement(By.name("query")).click();
    driver.findElement(By.name("query")).clear();
    driver.findElement(By.name("query")).sendKeys("dog");
    driver.findElement(By.name("search_form")).submit();
    try {
      assertTrue(driver.findElement(By.xpath("//section[@id='box-search-results']/div[3]/section/article[3]/a/div[2]/h4")).getText().matches("^[\\s\\S]*dog[\\s\\S]*$"));
    } catch (Error e) {
      verificationErrors.append(e.toString());
    }
    try {
      assertTrue(driver.findElement(By.xpath("//section[@id='box-search-results']/div[3]/section/article[2]/a/div[2]/h4")).getText().matches("^[\\s\\S]*dog[\\s\\S]*$"));
    } catch (Error e) {
      verificationErrors.append(e.toString());
    }
    try {
      assertTrue(driver.findElement(By.xpath("//section[@id='box-search-results']/div[3]/section/article/a/div[2]/h4")).getText().matches("^[\\s\\S]*dog[\\s\\S]*$"));
    } catch (Error e) {
      verificationErrors.append(e.toString());
    }
    {
      File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
      FileUtils.copyFile(scrFile, new File("src/test/resources/.png"));
    };
  }

  @AfterClass(alwaysRun = true)
  public void tearDown() throws Exception {
    driver.quit();
    String verificationErrorString = verificationErrors.toString();
    if (!"".equals(verificationErrorString)) {
      fail(verificationErrorString);
    }
  }

  private boolean isElementPresent(By by) {
    try {
      driver.findElement(by);
      return true;
    } catch (NoSuchElementException e) {
      return false;
    }
  }

  private boolean isAlertPresent() {
    try {
      driver.switchTo().alert();
      return true;
    } catch (NoAlertPresentException e) {
      return false;
    }
  }

  private String closeAlertAndGetItsText() {
    try {
      Alert alert = driver.switchTo().alert();
      String alertText = alert.getText();
      if (acceptNextAlert) {
        alert.accept();
      } else {
        alert.dismiss();
      }
      return alertText;
    } finally {
      acceptNextAlert = true;
    }
  }
}
