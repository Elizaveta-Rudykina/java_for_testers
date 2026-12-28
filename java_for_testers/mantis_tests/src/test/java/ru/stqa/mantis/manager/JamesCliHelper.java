package ru.stqa.mantis.manager;


import java.io.IOException;
import java.nio.file.Path;

public class JamesCliHelper extends HelperBase{

    public JamesCliHelper(ApplicationManager manager) {
        super(manager);
    }

    public void addUser(String email, String password) {
        ProcessBuilder cmd = new ProcessBuilder(
                "java", "-cp", "james-server-jpa-app.lib/*",
                "org.apache.james.cli.ServerCmd",
                "AddUser", email, password
        )
                .directory(Path.of(manager.property("james.workingDir")).toFile())
                .redirectErrorStream(true);

        Process process = null;
        try {
            process = cmd.start();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        try (var reader = process.inputReader();
             var writer = new java.io.StringWriter()) {
            reader.transferTo(writer);
            String out = writer.toString();
            if (process.waitFor() != 0) {
                throw new RuntimeException(out);
            }
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
