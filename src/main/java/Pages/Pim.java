package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Pim extends Base {
    private By elementPIM = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-navigation > aside > nav > div.oxd-sidepanel-body > ul > li:nth-child(2) > a");
    private By elementAddPim = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.orangehrm-paper-container > div.orangehrm-header-container > button");
    private By elementFirstName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[1]/div[2]/input");
    private By elementLastName = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[1]/div/div/div[2]/div[3]/div[2]/input");
    private By elementID = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input");
    private By elementButtonSaveEmplo = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

    public Pim(WebDriver driver){}

    public void clickPim(){
        explicitclickeable(elementPIM);
        drawBorder(elementPIM);
        click(elementPIM);
    }
    public void clickAddPim(){
        explicitclickeable(elementAddPim);
        drawBorder(elementAddPim);
        click(elementAddPim);
    }
    public void setFirstName(String firstName){
        explicitclickeable(elementFirstName);
        drawBorder(elementFirstName);
        type(elementFirstName, firstName);
    }
    public void setLastName(String lastName){
        explicitclickeable(elementLastName);
        drawBorder(elementLastName);
        type(elementLastName, lastName);
    }
    public void setElementID(String id){
        explicitclickeable(elementID);
        drawBorder(elementID);
        type(elementID, id);
    }
    public void clickSaveEmplo(){
        explicitclickeable(elementButtonSaveEmplo);
        drawBorder(elementButtonSaveEmplo);
        click(elementButtonSaveEmplo);}
}
