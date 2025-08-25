package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class NewUserPage extends BasePage{
    private final By createUser = By.cssSelector(".action-item-button");
    private final By UserVerification = By.cssSelector(".flex.items-center.bg-green-50");

    public NewUserPage(WebDriver driver) {
        super(driver);
    }

    public createUserPage clickUser(){
        clickElement(createUser);
        return new createUserPage(driver);
    }

    public String CheckCreateUser(){
        return getElementText(UserVerification);
    }
}
