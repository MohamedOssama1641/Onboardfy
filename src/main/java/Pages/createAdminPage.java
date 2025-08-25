package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class createAdminPage extends BasePage{
    private final By EmailInput = By.id("admin_user_email");
    private final By FullNameInput = By.id("admin_user_full_name");
    private final By JopTitleInput = By.id("admin_user_job_title_id");
    private final By SeniorityInput = By.id("admin_user_seniority_level_id");
    private final By RoleInput = By.id("admin_user_role_ids_1");
    private final By SubmitButton = By.cssSelector("#admin_user_submit_action input");

    public createAdminPage(WebDriver driver) {
        super(driver);
    }

    public void enterEmail(String Text){
        enterText(EmailInput,Text);
    }

    public void enterFullname(String Text){
        enterText(FullNameInput,Text);
    }

    public void enterJopTitle(String Text){
        selectDropDownByText(JopTitleInput,Text);
    }

    public void enterSeniority(String Text){
        selectDropDownByText(SeniorityInput,Text);
    }

    public void enterRole(){
        checkCheckbox(RoleInput);
    }

    public Adminstrator clickCreate(){
        clickElement(SubmitButton);
        return new Adminstrator(driver);
    }

}
