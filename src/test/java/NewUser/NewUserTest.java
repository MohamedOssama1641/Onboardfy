package NewUser;

import Base.BaseTest;
import Pages.DashBoard;
import Pages.NewUserPage;
import Pages.createUserPage;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NewUserTest extends BaseTest {
    @Test
    public void UserTest(){
        SoftAssert softAssert = new SoftAssert();
        loginPage.EnterEmail("admin@example.com");
        loginPage.EnterPassword("Password_eSpace2025$");
        DashBoard dashBoard = loginPage.clickSignIn();
        softAssert.assertEquals(dashBoard.setVerifyLogIn(),"Dashboard","WrongLogin");
        NewUserPage newUserPage = dashBoard.clickUser();
        createUserPage createUserPage = newUserPage.clickUser();
        createUserPage.enterEmail("Test@espace.com.eg");
        createUserPage.setJopInput("Software Engineer");
        createUserPage.setMentorInput("dina.mohamed@espace.com.eg");
        newUserPage = createUserPage.clickCreateUser();
        softAssert.assertTrue(newUserPage.CheckCreateUser().contains("User was successfully created"),"Wrong Creation");

        softAssert.assertAll();
    }
}
