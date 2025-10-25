# Automate-Daily-Finance-App-Using-testNG
### Tools Used: Selenium WebDriver, TestNG, Java

## 🧩 Project Overview
This project automates key functionalities of the Daily Finance App to ensure that the user management processes — including Sign Up and Login — work efficiently and reliably. Using Selenium WebDriver for browser automation and TestNG for test management, this project demonstrates how data-driven testing can enhance the accuracy and scalability of QA automation.

## 🚀 Automated Test Areas
1. Sign Up Automation
- Scenario 1: User signs up by filling all available fields in the registration form.
- Scenario 2: User signs up by filling only the mandatory fields.
All user data entered during sign-up are stored in a structured user.json file for later use.

#### 📁 user.json Output Example
After the sign-up test execution, the system generates a JSON file that stores user details.
Below is a screenshot of the generated file:
<img width="755" height="392" alt="image" src="https://github.com/user-attachments/assets/406c59b4-185f-4a85-9967-a8b8d783c398" />

2. Login Automation using JSON Data
The system retrieves user credentials from the users.json file.
Using this saved data, the test automates login validation to ensure that only valid users can access the app.
#### 🎥 Demo Video: https://drive.google.com/file/d/1FMXg7yTTqyR8s5LU7srMgPoDzgEVJvq3/view?usp=drive_link 

3. Login Automation using CSV Data
Multiple usernames and passwords are stored in the users.csv file.
The test iterates through each record, automatically performing login attempts for each user and validating success.
This approach demonstrates data-driven testing using external CSV sources.
#### 🎥 Demo Video: https://drive.google.com/file/d/1_WaC_-b4CUsiHXSpt6L73OWYpUjfG9vl/view?usp=drive_link 

### 🧾 Automation Reports
<img width="1366" height="568" alt="testNG" src="https://github.com/user-attachments/assets/59f51101-add7-4e82-9031-a4288b1e4a91" />

