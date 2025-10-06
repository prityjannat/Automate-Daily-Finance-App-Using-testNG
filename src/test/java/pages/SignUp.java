package pages;

import initial.UserModel;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.IOException;
import java.util.List;

public class SignUp {
    @FindBy(id = "firstName")
    WebElement txtFirstName;
    @FindBy(id = "lastName")
    WebElement txtLastName;
    @FindBy(id = "email")
    WebElement txtEmail;
    @FindBy(id = "password")
    WebElement txtPassword;
    @FindBy(id = "phoneNumber")
    WebElement txtPhone;
    @FindBy(id = "address")
    WebElement txtAddress;
    @FindBy(css = "[type=radio]")
    List<WebElement> btnGender;
    @FindBy(css = "[type=checkbox]")
    WebElement clickCheckbox;
    @FindBy(id = "register")
    WebElement btnSubmit;

    public SignUp(WebDriver driver){
        PageFactory.initElements(driver,this);
    }
    public void doSignUp(UserModel usermodel) throws IOException, ParseException {
        txtFirstName.sendKeys(usermodel.getFname());
        txtLastName.sendKeys(usermodel.getLname()!=null?usermodel.getLname():"");
        txtEmail.sendKeys(usermodel.getEmail());
        txtPassword.sendKeys(usermodel.getPassword());
        txtPhone.sendKeys(usermodel.getPhone());
        txtAddress.sendKeys(usermodel.getAddress()!=null?usermodel.getAddress():"");
        btnGender.get(1).click();
        clickCheckbox.click();
        btnSubmit.click();

       // Utils.saveData(new JSONObject());
    }
}
