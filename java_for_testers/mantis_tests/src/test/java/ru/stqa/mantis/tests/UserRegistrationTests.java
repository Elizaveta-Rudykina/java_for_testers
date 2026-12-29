package ru.stqa.mantis.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.stqa.mantis.common.CommonFunctions;
import ru.stqa.mantis.model.UserData;

import java.time.Duration;

public class UserRegistrationTests extends TestBase{

    @Test
    void canRegisterUser(){
        var username = CommonFunctions.randomString(8);
        var email = String.format("%s@localhost", username);
        var password = "password";
        //app.jamesCli().addUser(email, password);
        app.jamesApi().addUser(email, password);
        app.session().startSignUp(username, email);
        var messages = app.mail().receive(email, password, Duration.ofSeconds(10));
        var url = app.mail().extractUrl(messages);
        app.session().completeSignUp(url, username, password);
        app.http().login(username, password);
        Assertions.assertTrue(app.http().isLoggedIn());
    }

    @Test
    void canRegisterUserRestApi() {
        var username = CommonFunctions.randomString(8);
        var email = String.format("%s@localhost", username);
        var password = "password";
        app.jamesApi().addUser(email, password);
        app.rest().createUser(new UserData()
                .withUsername(username)
                .withEmail(email));

        var messages = app.mail().receive(email, password, Duration.ofSeconds(10));
        var url = app.mail().extractUrl(messages);
        app.session().completeSignUp(url, username, password);
        app.http().login(username, password);
        Assertions.assertTrue(app.http().isLoggedIn());
    }
}
