package ru.stqa.mantis.tests;

import org.junit.jupiter.api.Test;

public class UserRegistrationTests extends TestBase{

    @Test
    void canRegisterUser(String username){
        var email = String.format("%s@localhost", username);
        //Создать адрес на почтовом сервере (JamesHelper)
        //Заполнить форму создания в браузере
        //Отправить форму создания
        //Ждём пока письмо отправится на почту
        //Получить письмо с почты (MailHelper)
        //Извлечь ссылку из письма
        //В браузере пройти по ссылке и завершить регистрацию
        //Проверка, что пользователь может залогиниться (HttpSessionHelper)
    }
}
