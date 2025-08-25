package NewAdmin;

import Base.BaseTest;
import Pages.Adminstrator;
import Pages.DashBoard;
import Pages.createAdminPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NewAdminTest extends BaseTest {
    @Test
    public void TestAdmin(){
        SoftAssert softAssert = new SoftAssert();
        loginPage.EnterEmail("admin@example.com");
        loginPage.EnterPassword("Password_eSpace2025$");
        DashBoard dashBoard = loginPage.clickSignIn();
        softAssert.assertEquals(dashBoard.setVerifyLogIn(),"Dashboard","WrongLogin");
        Adminstrator adminstrator = dashBoard.clickAdmin();
        createAdminPage createAdminPage = adminstrator.clickNewAdmin();
        createAdminPage.enterEmail("Test1641@example.com");
        createAdminPage.enterFullname("Test Trying");
        createAdminPage.enterJopTitle("Software Engineer");
        createAdminPage.enterSeniority("Junior - E");
        createAdminPage.enterRole();
        adminstrator = createAdminPage.clickCreate();
        softAssert.assertTrue(adminstrator.getSuccessValidation().contains("Invitation sent."),"Error in creation");

        softAssert.assertAll();
    }
}
