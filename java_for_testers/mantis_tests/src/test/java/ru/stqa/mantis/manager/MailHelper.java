package ru.stqa.mantis.manager;

import jakarta.mail.*;
import ru.stqa.mantis.model.MailMessage;

import java.io.IOException;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MailHelper extends HelperBase {
    
    public MailHelper(ApplicationManager manager) {
        super(manager);
    }

    private static Folder getInbox(String username, String password) {
        try {
            Session session = Session.getInstance(new Properties()); //сессия для обращения к почте
            Store store = session.getStore("pop3");          //получаем доступ к хранилищу почты
            store.connect("localhost", username, password);
            return store.getFolder("INBOX");                   //в pop3 есть только один ящик
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public List<MailMessage> receive(String username, String password, Duration duration) {
        var start = System.currentTimeMillis();
        while (System.currentTimeMillis() < start + duration.toMillis()) {
            try {
                var inbox = getInbox(username, password);
                inbox.open(Folder.READ_ONLY); //режим открытия ящика - только для чтения
                var messages = inbox.getMessages(); //возвращает массив Message
                var result = Arrays.stream(messages)
                        .map(m -> {
                            try {
                                return new MailMessage().withFrom(m.getFrom()[0].toString())
                                        .withContent((String) m.getContent());
                            } catch (MessagingException | IOException e) {
                                throw new RuntimeException(e);
                            }
                        })
                        .toList();
                inbox.close();
                inbox.getStore().close();
                if (!result.isEmpty()) {
                    return result;
                }
            } catch (MessagingException e) {
                throw new RuntimeException(e);
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        throw new RuntimeException("No mail was received");
    }

    public void drain(String username, String password) {
        var inbox = getInbox(username, password);
        try {
            inbox.open(Folder.READ_WRITE);
            Arrays.stream(inbox.getMessages())
                    .forEach(m -> {
                        try {
                            m.setFlag(Flags.Flag.DELETED, true);
                        } catch (MessagingException e) {
                            throw new RuntimeException(e);
                        }
                    });
            inbox.close();
            inbox.getStore().close();
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public String extractUrl(List<MailMessage> messages) {
        var text = messages.getFirst().content();
        Pattern pattern = Pattern.compile("http://\\S*"); // \\S - всё, что НЕ пробел, * - моного символов
        Matcher matcher = pattern.matcher(text);
        if(matcher.find()){
            return text.substring(matcher.start(), matcher.end());
        } else {
            throw new RuntimeException("No url found");
        }
    }
}
