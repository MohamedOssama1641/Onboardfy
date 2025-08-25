package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Adminstrator extends BasePage{
    private final By NewAdminButtom = By.cssSelector(".action-item-button");
    private final By successValidation = By.cssSelector("[class=\"flex items-center gap-3 p-4 mb-2 rounded-lg bg-green-50 text-green-800 dark:bg-green-800 dark:text-green-400\"]\n");

    public Adminstrator(WebDriver driver) {
        super(driver);
    }

    public createAdminPage clickNewAdmin(){
        clickElement(NewAdminButtom);
        return new createAdminPage(driver);
    }

    public String getSuccessValidation(){
        return getElementText(successValidation);
    }
}
