package ru.stqa.mantis.manager;


import java.io.IOException;
import java.nio.file.Path;

public class JamesCliHelper extends HelperBase{

    public JamesCliHelper(ApplicationManager manager) {
        super(manager);
    }

    public void addUser(String email, String password) throws IOException, InterruptedException {
        ProcessBuilder cmd = new ProcessBuilder(
                "java", "-cp", "james-server-jpa-app.lib/*",
                "org.apache.james.cli.ServerCmd",
                "AddUser", email, password
        )
                .directory(Path.of(manager.property("james.workingDir")).toFile())
                .redirectErrorStream(true);

        Process process = cmd.start();
        String out;
        try (var reader = process.inputReader()) {
            out = reader.readAllAsString();
        }
        if (process.waitFor() != 0) {
            throw new RuntimeException(out);
        }
    }
}
