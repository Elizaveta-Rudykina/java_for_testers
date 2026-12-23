package ru.stqa.mantis.manager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SessionHelper extends HelperBase {

    public SessionHelper(ApplicationManager manager) {
        super(manager);
    }

    public void login(String user, String password) {
        type(By.name("username"), user);
        click(By.cssSelector("input[type='submit']"));
        type(By.name("password"), password);
        click(By.cssSelector("input[type='submit']"));
    }

    public boolean isLoggedIn() {
        return isElementPresent(By.cssSelector("span.user-info"));
    }

    public void signUp(String username, String email) {
        openSignupPage();
        fillSignupForm(username, email);
        submitSignup();
    }

    public void completeSignup(String confirmationUrl, String username, String password) {
        confirmEmail(confirmationUrl);
        type(By.name("realname"), username);
        type(By.name("password"), password);
        type(By.name("password_confirm"), password);
        click(By.cssSelector("button[type='submit']"));
    }

    private void submitSignup() {
        click(By.cssSelector("input[type='submit']"));
    }

    private void fillSignupForm(String username, String email) {
        type(By.name("username"), username);
        type(By.name("email"), email);
    }

    private void openSignupPage() {
        click(By.cssSelector("a[href='signup_page.php']"));
    }

    private void confirmEmail(String confirmationUrl) {
        manager.driver().get(confirmationUrl);
    }
}
