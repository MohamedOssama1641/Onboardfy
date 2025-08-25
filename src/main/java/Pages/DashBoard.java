package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashBoard extends BasePage{
    private final By VerifyLogIn = By.cssSelector(".text-2xl.font-semibold");
    private final By AdminstratorButtom = By.xpath("//*[text()=\"Administrator\"]");
    private final By NewDocument = By.cssSelector("[data-item-id=\"onboarding_documents\"]\n");
    private final By UserPage = By.cssSelector("[data-item-id=\"users\"]");


    public DashBoard(WebDriver driver) {
        super(driver);
        this.driver = driver;
    }

    public String setVerifyLogIn(){
        return getElementText(VerifyLogIn);
    }

    public Adminstrator clickAdmin(){
        clickElement(AdminstratorButtom);
        return new Adminstrator(driver);
    }

    public createDocument clickDocument(){
        clickElement(NewDocument);
        return new createDocument(driver);
    }

    public NewUserPage clickUser(){
        clickElement(UserPage);
        return new NewUserPage(driver);
    }
}
