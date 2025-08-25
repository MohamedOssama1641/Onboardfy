package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class createUserPage extends BasePage{
    private final By EmailInput = By.id("user_email");
    private final By jopInput = By.id("user_job_title_id");
    private final By MentorInput = By.id("user_mentor_id");
    private final By CreateButton = By.cssSelector("[value=\"Create User\"]");

    public createUserPage(WebDriver driver) {
        super(driver);
    }

    public void enterEmail(String Text){
        enterText(EmailInput,Text);
    }

    public void setMentorInput(String Text){
        selectDropDownByText(MentorInput,Text);
    }

    public void setJopInput(String Text){
        selectDropDownByText(jopInput,Text);
    }

    public NewUserPage clickCreateUser(){
        clickElement(CreateButton);
        return new  NewUserPage(driver);
    }
}
