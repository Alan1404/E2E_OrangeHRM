package TestEscenario;

import Pages.*;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HappyPath {

    WebDriver driver;
    Login login;
    Dashboard dashboard;
    Admin admin;
    Pim pim;
    Success success;
    SecondLogin secondLogin;

    public static String usuarioRecienCreado;

    @BeforeTest
    public void setUp(){
        login = new Login(driver);
        driver= login.ChromeDriverConection();
        login.visit("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }
    @Test(priority = 1)
    public void login() throws InterruptedException {
        login = new Login(driver);
        login.setEmail("Admin");
        login.setPassw("admin123");
        login.clickLogin();
    }
    @Test(priority = 2)
    public void pim() throws InterruptedException{
        pim = new Pim(driver);
        pim.clickPim();
        pim.clickAddPim();
        pim.setFirstName("Alan");
        pim.setLastName("Anguiano");
        pim.setElementID("082372");
        pim.clickSaveEmplo();
        Thread.sleep(5000);
    }

    @Test(priority = 3)
    public void dashboard() throws InterruptedException{
        dashboard = new Dashboard(driver);
        dashboard.clickAdmin();
    }
    @Test(priority = 4)
    public void admin() throws InterruptedException{
        admin = new Admin(driver);
        String usuarioUnico = "Alan" + System.currentTimeMillis();
        usuarioRecienCreado = usuarioUnico;
        admin.clickAdd();
        admin.clickUserRole();
        admin.clickESS();
        admin.setEmployeeName("alan anguian");
        Thread.sleep(2000);
        admin.clickElementR();
        admin.clickElementstatus();
        admin.clickElementEnable();
        admin.setElementUsername(usuarioUnico);
        admin.setelementPassword("admin123");
        admin.setElementConfPass("admin123");
        admin.scrollButtonSave();
        admin.clickButtonSave();
        Thread.sleep(5000);
    }
    @Test(priority = 5)
    public void success() throws InterruptedException{
        success = new Success(driver);
        success.clickElementAccount();
        Thread.sleep(5000);
        success.clickelementLogout();
    }
    @Test(priority = 6)
    public void secondLogin() throws InterruptedException{
        secondLogin = new SecondLogin(driver);
        secondLogin.setSecondEmail(usuarioRecienCreado);
        secondLogin.setSecondPassw("admin123");
        secondLogin.clickSecondLogin();
    }
}
