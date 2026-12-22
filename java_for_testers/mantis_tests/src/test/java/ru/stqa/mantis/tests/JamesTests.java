package ru.stqa.mantis.tests;

import org.junit.jupiter.api.Test;
import ru.stqa.mantis.common.CommonFunctions;

import java.io.IOException;

public class JamesTests extends TestBase {

    @Test
    void canCreateUser() throws IOException, InterruptedException {
        app.jamesCli().addUser(
                "&s@localhost".formatted(CommonFunctions.randomString(8)),
                "password");
    }
}
