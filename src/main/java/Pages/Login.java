package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Login extends Base {
    private By elementEmail = By.name("username");
    private By elementPassw = By.name("password");
    private By elementLogin = By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[2]/form/div[3]/button");

    public Login(WebDriver driver){}

    public void setEmail(String email){
        explicitclickeable(elementEmail);
        drawBorder(elementEmail);
        type(elementEmail, email);
    }
    public void setPassw(String passw){
        explicitclickeable(elementPassw);
        drawBorder(elementPassw);
        type(elementPassw, passw);
    }
    public void clickLogin(){
        explicitclickeable(elementLogin);
        drawBorder(elementLogin);
        click(elementLogin);
    }
}
