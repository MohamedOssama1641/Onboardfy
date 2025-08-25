package NewDoc;

import Base.BaseTest;
import Pages.AddDocument;
import Pages.DashBoard;
import Pages.createDocument;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class NewDocTest extends BaseTest {
    @Test
    public void DocTest(){
        SoftAssert softAssert = new SoftAssert();
        loginPage.EnterEmail("admin@example.com");
        loginPage.EnterPassword("Password_eSpace2025$");
        DashBoard dashBoard = loginPage.clickSignIn();
        softAssert.assertEquals(dashBoard.setVerifyLogIn(),"Dashboard","WrongLogin");
        createDocument createDocument = dashBoard.clickDocument();
        AddDocument addDocument = createDocument.clickCreateDocument();
        addDocument.EnterDocName("Test852");
        addDocument.EnterDocLink("https://drive.google.com/file/d/1Hns4jKxPdpv3AnaJO0AwAXxtoFJ4hiyx/view?usp=sharing");
        createDocument = addDocument.clickDocButton();
        softAssert.assertTrue(createDocument.CheckCreateDoc().contains("Onboarding Document was successfully created."),"Wrong Creation");

        softAssert.assertAll();
    }
}
