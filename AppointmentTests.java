import org.testng.Assert;
import org.testng.annotations.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import name.AppointmentPage;

public class AppointmentTests {
    WebDriver driver;
    AppointmentPage page;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        page = new AppointmentPage(driver);
        driver.get("https://healthapp.yaksha.com");
        page.login("admin", "pass123");
    }

    @Test
    public void tc01_ValidateTitleAndURL() {
        Assert.assertEquals(page.getTitle(), "DaphneHealth");
        Assert.assertEquals(page.getUrl(), "https://healthapp.yaksha.com/Home/Index");
    }

    @Test
    public void tc02_LoginIsSuccessful() {
        // Already covered in @BeforeClass, so just assert you are logged in
        Assert.assertTrue(driver.getCurrentUrl().contains("/Home/Index"));
    }

    @Test
    public void tc03_NewPatientButtonShowsForm() {
        page.clickNewPatientBtn();
        Assert.assertTrue(page.isPatientInfoSectionDisplayed());
    }

    @Test
    public void tc04_CareOfPersonContactTextboxPresent() {
        Assert.assertTrue(page.isCareOfPersonContactPresent());
    }

    @Test
    public void tc05_CareOfPersonTextboxPlaceholderCorrect() {
        Assert.assertEquals(page.getCareOfPersonTextboxPlaceholder(), "Care Taker Person");
    }

    @Test
    public void tc06_ErrorMessageForEmptyLastName() {
        page.clickPrintInvoiceWithoutLastName();
        Assert.assertEquals(page.getErrorMessage(), "Last Name is required.");
    }

    @Test
    public void tc07_FillDetailsAndValidatePhone() {
        page.fillPatientForm("John", "M", "Doe", "30", "7894561230");
        Assert.assertEquals(page.getPhoneNumberValue(), "7894561230");
    }

    @Test
    public void tc08_ValidateDOBAndDatePickerPresence() {
        Assert.assertTrue(page.isDOBCheckboxPresent());
        Assert.assertTrue(page.isDatePickerPresent());
    }

    @Test
    public void tc09_SuccessNotificationExternalReferrer() {
        page.addExternalReferrer("TestReferrer");
        Assert.assertTrue(page.isSuccessMsgDisplayed());
    }

    // API tests: see next section!
    @AfterClass
    public void tearDown() {
        driver.quit();
    }
}
