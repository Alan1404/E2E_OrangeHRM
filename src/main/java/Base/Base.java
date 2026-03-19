package Base;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Base {
    private static WebDriver driver;

    public Base(WebDriver driver){this.driver = driver;}

    public Base(){}

    public WebDriver ChromeDriverConection(){
        System.setProperty("webdriver.chrome.driver","C:\\Users\\ALAN\\OneDrive\\Documentos\\chromedriver-win64 Versiones\\chromedriver-win64\\chromedriver146.exe");
        driver = new ChromeDriver();
        return driver;
    }
    public void visit(String url){
        driver.get(url);
        driver.manage().window().maximize();
    }
    public void click(By locator){
        driver.findElement(locator).click();
    }
    public void type(By locator, String inputText){
        driver.findElement(locator).sendKeys(inputText);
    }
    public void scroll(By element ) {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView();", driver.findElement(element));
    }
    public void drawBorder(By element) {
        String jsSyyle = "'3px solid green'";
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].style.border=" + jsSyyle, driver.findElement(element));
    }
    public void explicitvisibility(By element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.visibilityOfElementLocated(element));
    }
    public void explicitclickeable(By element) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }
}
