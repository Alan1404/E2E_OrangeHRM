package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Success extends Base {
    private By elementAccount = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/span");
    private By elementLogout = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/header/div[1]/div[3]/ul/li/ul/li[4]");

    public Success(WebDriver driver){}

    public void clickElementAccount(){
        explicitclickeable(elementAccount);
        drawBorder(elementAccount);
        click(elementAccount);}
    public void clickelementLogout(){
        explicitclickeable(elementLogout);
        drawBorder(elementLogout);
        click(elementLogout);}
}
