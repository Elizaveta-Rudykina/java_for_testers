package ru.stqa.addressbook.manager;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;

public class HelperBase {

    protected final ApplicationManager manager;

    public HelperBase(ApplicationManager manager) {
        this.manager = manager;
    }

    protected void openHomePage() {
            click(By.linkText("home"));
    }

    protected void click(By locator) {
        manager.driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        click(locator);
        manager.driver.findElement(locator).clear();
        manager.driver.findElement(locator).sendKeys(text);
    }

    public boolean isElementPresent(By locator) { //метод, который проверяет есть ли на странице такой элемент
        try{
            manager.driver.findElement(locator); //ищем элемент по переданному параметру
            return true; //если нашли
        } catch(NoSuchElementException exception){
            return false; //исключение означает, что не нашли
        }
    }
}
