package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class LogoutPage {
    @FindBy(css = "[data-testid=AccountCircleIcon]")
    WebElement imageIcon;
    @FindBy(tagName = "li")
    List<WebElement> combo;

    public LogoutPage(WebDriver driver){
        PageFactory.initElements(driver,this);
    }
    public void doLogout(){
        imageIcon.click();
        combo.get(1).click();
    }
}
