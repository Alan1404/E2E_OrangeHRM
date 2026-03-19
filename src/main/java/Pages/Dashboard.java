package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard extends Base {
    private By elementAdmin = By.xpath("//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a");


    public Dashboard(WebDriver driver){}
    public void clickAdmin(){
        explicitclickeable(elementAdmin);
        drawBorder(elementAdmin);
        click(elementAdmin);
    }

}
