package Pages;

import Base.Base;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Admin extends Base {
    private By elementAdd = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div.orangehrm-paper-container > div.orangehrm-header-container > button");
    private By elementUserRole = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div/div[2]/i");
    private By elementESS = By.xpath("//div[@role='listbox']//span[text()='ESS']");
    private By elementEmployeeName = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(2) > div > div:nth-child(2) > div > div > input");
    private By elementR = By.xpath("//div[@role='listbox']//div[@role='option'][1]");
    private By elementStatus = By.xpath("//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[2]/i");
    private By elementEnable = By.xpath("//div[@role='listbox']//span[text()='Enabled']");
    private By elementUserName = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div:nth-child(1) > div > div:nth-child(4) > div > div:nth-child(2) > input");
    private By elementPassword = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div.oxd-grid-item.oxd-grid-item--gutters.user-password-cell > div > div:nth-child(2) > input");
    private By elementConfPass = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-row.user-password-row > div > div:nth-child(2) > div > div:nth-child(2) > input");
    private By elementButtonSave = By.cssSelector("#app > div.oxd-layout.orangehrm-upgrade-layout > div.oxd-layout-container > div.oxd-layout-context > div > div > form > div.oxd-form-actions > button.oxd-button.oxd-button--medium.oxd-button--secondary.orangehrm-left-space");

    public Admin(WebDriver driver){}

    public void clickAdd(){
        explicitclickeable(elementAdd);
        drawBorder(elementAdd);
        click(elementAdd);
    }
    public void clickUserRole(){
        explicitclickeable(elementUserRole);
        drawBorder(elementUserRole);
        click(elementUserRole);
    }
    public void clickESS(){
        explicitclickeable(elementESS);
        drawBorder(elementESS);
        click(elementESS);
    }
    public void setEmployeeName(String employeeName){
        drawBorder(elementEmployeeName);
        type(elementEmployeeName, employeeName);
    }
    public void clickElementR(){
        explicitclickeable(elementR);
        drawBorder(elementR);
        click(elementR);
    }
    public void clickElementstatus(){
        explicitclickeable(elementStatus);
        drawBorder(elementStatus);
        click(elementStatus);}
    public void clickElementEnable(){
        explicitclickeable(elementEnable);
        drawBorder(elementEnable);
        click(elementEnable);
    }
    public void setElementUsername(String username){
        explicitclickeable(elementUserName);
        drawBorder(elementUserName);
        type(elementUserName, username);
    }
    public void setelementPassword(String password){
        explicitclickeable(elementPassword);
        drawBorder(elementPassword);
        type(elementPassword, password);
    }
    public void setElementConfPass(String confPass){
        explicitclickeable(elementConfPass);
        drawBorder(elementConfPass);
        type(elementConfPass, confPass);
    }
    public void scrollButtonSave(){
        scroll(elementButtonSave);}
    public void clickButtonSave(){
        explicitclickeable(elementButtonSave);
        drawBorder(elementButtonSave);
        click(elementButtonSave);}
}
