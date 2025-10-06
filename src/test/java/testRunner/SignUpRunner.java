package testRunner;

import com.github.javafaker.Faker;
import initial.Setup;
import initial.UserModel;
import org.json.simple.JSONObject;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.By;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Test;
import pages.SignUp;
import utils.Utils;

import java.io.IOException;

public class SignUpRunner extends Setup {
    @Test(priority = 1,description = "User can signup successfully")
    public void registration() throws IOException, ParseException {
        driver.findElement(By.partialLinkText("Register")).click();
        SignUp signUp = new SignUp(driver);
        Faker faker = new Faker();
        String fname = faker.name().firstName();
        String lname = faker.name().lastName();
        String email = "afrina"+ Utils.randomNumber(100,999)+"@gmail.com";
        String password = "afrina123";
        String phone = "01849009567";
        String address = "dhaka";

        UserModel userModel = new UserModel();
        userModel.setFname(fname);
        userModel.setLname(lname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhone(phone);
        userModel.setAddress(address);
        signUp.doSignUp(userModel);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("firstname",fname);
        jsonObject.put("lastname",lname);
        jsonObject.put("email",email);
        jsonObject.put("password",password);
        jsonObject.put("phone",phone);
        jsonObject.put("address",address);

        Utils.saveData(jsonObject,"./src/test/resources/users.json");

    }

    @Test(priority = 2, description = "User can sign up without mandatory field")
    public void registrationWithourField() throws IOException, ParseException {
        driver.findElement(By.partialLinkText("Register")).click();
        SignUp signUp = new SignUp(driver);
        Faker faker = new Faker();
        String fname = faker.name().firstName();
        String lname = faker.name().lastName();
        String email = "afrina"+ Utils.randomNumber(100,999)+"@gmail.com";
        String password = "afrina123";
        String phone = "01849009567";
        String address = "dhaka";

        UserModel userModel = new UserModel();
        userModel.setFname(fname);
      //  userModel.setLname(lname);
        userModel.setEmail(email);
        userModel.setPassword(password);
        userModel.setPhone(phone);
       // userModel.setAddress(address);
        signUp.doSignUp(userModel);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("firstname",fname);
     //   jsonObject.put("lastname",lname);
        jsonObject.put("email",email);
        jsonObject.put("password",password);
        jsonObject.put("phone",phone);
      //  jsonObject.put("address",address);

        Utils.saveData(jsonObject,"./src/test/resources/users.json");
    }

    @AfterMethod
    public void navigateToSignUpPage(){
        driver.navigate().to("https://dailyfinance.roadtocareer.net/");
    }
}
