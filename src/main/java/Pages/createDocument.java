package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class createDocument extends BasePage{
    private final By NewDocument = By.cssSelector(".action-item-button");
    private final By DocVerification = By.cssSelector(".flex.items-center.bg-green-50.text-green-800");

    public createDocument(WebDriver driver) {
        super(driver);
    }

    public AddDocument clickCreateDocument(){
        clickElement(NewDocument);
        return new AddDocument(driver);
    }

    public String CheckCreateDoc(){
        return getElementText(DocVerification);
    }
}
