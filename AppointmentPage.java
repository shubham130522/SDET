package name;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AppointmentPage {
    WebDriver driver;

    public AppointmentPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators (ensure these match your app UI)
    By titleLocator = By.tagName("title");
    By newPatientBtn = By.id("newPatientBtn");
    By patientInfoSection = By.id("patientInfoSection");
    By careOfPersonContact = By.id("careOfPersonContact");
    By careOfPersonTextbox = By.id("careOfPersonTextbox");
    By lastNameField = By.id("lastName");
    By printInvoiceBtn = By.id("printInvoiceBtn");
    By confirmBtn = By.id("confirmBtn");
    By errorMsg = By.id("errorMsg");
    By firstNameField = By.id("firstName");
    By middleNameField = By.id("middleName");
    By ageField = By.id("age");
    By contactNumberField = By.id("contactNumber");
    By haveDOBCheckbox = By.id("haveDOBCheckbox");
    By datePickerField = By.id("datepickerField");
    By externalCheckbox = By.id("externalCheckbox");
    By addReferrerIcon = By.id("addReferrerIcon");
    By referrerNameField = By.id("referrerName");
    By addButton = By.id("addButton");
    By successMsg = By.id("successMsg");

    // Basic Actions
    public String getTitle() { return driver.getTitle(); }
    public String getUrl() { return driver.getCurrentUrl(); }
    public void login(String username, String password) {
        driver.findElement(By.id("username")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("signInBtn")).click();
    }
    public void clickNewPatientBtn() { driver.findElement(newPatientBtn).click(); }
    public boolean isPatientInfoSectionDisplayed() { return driver.findElements(patientInfoSection).size() > 0; }
    public boolean isCareOfPersonContactPresent() { return driver.findElements(careOfPersonContact).size() > 0; }
    public String getCareOfPersonTextboxPlaceholder() { return driver.findElement(careOfPersonTextbox).getAttribute("placeholder"); }
    public void clickPrintInvoiceWithoutLastName() {
        driver.findElement(printInvoiceBtn).click();
        driver.findElement(confirmBtn).click();
    }
    public String getErrorMessage() { return driver.findElement(errorMsg).getText(); }
    public void fillPatientForm(String firstName, String middleName, String lastName, String age, String contact) {
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(middleNameField).sendKeys(middleName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(ageField).sendKeys(age);
        driver.findElement(contactNumberField).sendKeys(contact);
    }
    public String getPhoneNumberValue() { return driver.findElement(contactNumberField).getAttribute("value"); }
    public boolean isDOBCheckboxPresent() { return driver.findElements(haveDOBCheckbox).size() > 0; }
    public boolean isDatePickerPresent() { return driver.findElements(datePickerField).size() > 0; }
    public void addExternalReferrer(String referrerName) {
        driver.findElement(externalCheckbox).click();
        driver.findElement(addReferrerIcon).click();
        driver.findElement(referrerNameField).sendKeys(referrerName);
        driver.findElement(addButton).click();
    }
    public boolean isSuccessMsgDisplayed() { return driver.findElement(successMsg).getText().contains("Success update"); }
}
