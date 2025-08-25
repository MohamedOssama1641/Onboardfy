package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AddDocument extends BasePage{
    private final By DocName = By.id("onboarding_document_knowledge_source_name");
    private final By DocLink = By.id("onboarding_document_knowledge_source_url");
    private final By DocButton = By.cssSelector("[type=\"submit\"]");

    public AddDocument(WebDriver driver) {
        super(driver);
    }

    public void EnterDocName(String Text){
        enterText(DocName,Text);
    }

    public void EnterDocLink(String Text){
        enterText(DocLink,Text);
    }

    public createDocument clickDocButton(){
        clickElement(DocButton);
        return new createDocument(driver);
    }
}
