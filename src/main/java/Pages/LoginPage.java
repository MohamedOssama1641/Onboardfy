package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By EmailInput = By.id("admin_user_email");
    private final By PasswordInput = By.id("admin_user_password");
    private final By SigninButtom = By.cssSelector("#admin_user_submit_action .w-full");

    public LoginPage(WebDriver driver){
        super(driver);
        this.driver = driver;
    }

    public void EnterEmail(String Text){
        enterText(EmailInput,Text);
    }

    public void EnterPassword(String Text){
        enterText(PasswordInput,Text);
    }

    public DashBoard clickSignIn(){
        clickElement(SigninButtom);
        return new DashBoard(driver);
    }
}
