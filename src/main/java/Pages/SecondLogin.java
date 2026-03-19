package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecondLogin extends Base {
    private By elementSecondEmail = By.name("username");
    private By elementSecondPassw = By.name("password");
    private By elementSecondLogin = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");

    public SecondLogin(WebDriver driver){}
    public void setSecondEmail(String secondEmail){
        explicitclickeable(elementSecondEmail);
        drawBorder(elementSecondEmail);
        type(elementSecondEmail, secondEmail);
    }
    public void setSecondPassw(String secondPassw){
        explicitclickeable(elementSecondPassw);
        drawBorder(elementSecondPassw);
        type(elementSecondPassw, secondPassw);}
    public void clickSecondLogin(){
        explicitclickeable(elementSecondLogin);
        drawBorder(elementSecondLogin);
        click(elementSecondLogin);}
}
