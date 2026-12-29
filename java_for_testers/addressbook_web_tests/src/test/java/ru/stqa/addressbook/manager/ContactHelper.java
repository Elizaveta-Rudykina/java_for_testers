package ru.stqa.addressbook.manager;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import ru.stqa.addressbook.model.ContactData;
import org.openqa.selenium.By;
import ru.stqa.addressbook.model.GroupData;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ContactHelper extends HelperBase {

    public ContactHelper(ApplicationManager manager) {
        super(manager);
    }

    public void createContact(ContactData contact) {
        openNewContactPage();
        fillContactForm(contact, true);
        submitContactCreation();
        returnToHomePage();
    }

    public void createContact(ContactData contact, GroupData group) {
        openNewContactPage();
        fillContactForm(contact, true);
        selectGroup(group);
        submitContactCreation();
        returnToHomePage();
    }

    public void modifyContact(ContactData contact, ContactData modifiedContact) {
        openHomePage();
        initContactModification(contact);
        fillContactForm(modifiedContact, false);
        submitContactModification();
        returnToHomePage();
    }

    public void removeContact(ContactData contact) {
        openHomePage();
        selectContact(contact);
        removeSelectedContact();
        returnToHomePage();
    }

    public void addContactToGroup(ContactData contact, GroupData group) {
        openHomePage();
        selectContact(contact);
        selectGroupForContact(group);
        addContactToGroup();
        returnToSelectedGroupPage(group);
        removeGroupSelection();
    }

    public void removeContactFromGroup(ContactData contact, GroupData group) {
        openHomePage();
        selectGroupWithContacts(group);
        selectContact(contact);
        removeContactFromGroup();
        returnToSelectedGroupPage(group);
        removeGroupSelection();
    }

    private void selectGroupWithContacts(GroupData group) {
        new Select(manager.driver.findElement(By.name("group"))).selectByValue(group.id());
    }

    private void removeGroupSelection() {
        new Select(manager.driver.findElement(By.name("group"))).selectByValue("");
    }

    private void selectGroupForContact(GroupData group) {
        new Select(manager.driver.findElement(By.name("to_group"))).selectByValue(group.id());
    }

    private void fillContactForm(ContactData contact, boolean selectGroup) {
        type(By.name("firstname"), contact.firstName());
        type(By.name("middlename"), contact.middleName());
        type(By.name("lastname"), contact.lastName());
        type(By.name("address"), contact.address());
        type(By.name("home"), contact.homePhone());
        type(By.name("mobile"), contact.mobilePhone());
        type(By.name("work"), contact.workPhone());
        type(By.name("email"), contact.email());
        type(By.name("email2"), contact.email2());
        type(By.name("email3"), contact.email3());
        type(By.name("homepage"), contact.homepage());
        dropdownSelect("bday", contact.birthDay(), "-");
        dropdownSelect("bmonth", contact.birthMonth(), "-");
        type(By.name("byear"), contact.birthYear());
        attachPhoto(contact.photo());
        if(selectGroup) {
            dropdownSelect("new_group", contact.group(), "[none]");
        }

    }

    public List<ContactData> getList() {
        openHomePage();
        ArrayList<ContactData> contacts = new ArrayList<>();
        var rows = manager.driver.findElements(By.cssSelector("tr[name='entry']"));
        for(var row : rows) {
            var checkbox = row.findElement(By.name("selected[]"));
            String id = checkbox.getAttribute("id");
            var tds = row.findElements(By.tagName("td"));
            var lastName = tds.get(1).getText().trim();
            var firstName = tds.get(2).getText().trim();
            contacts.add(new ContactData().withId(id).withFirstAndLastNames(firstName, lastName));
        }
        return contacts;
    }

    protected void dropdownSelect(String name, String option, String empty) {
        if(option == null || option.isEmpty()) {
            manager.driver.findElement(By.xpath("//select[@name='%s']/option[. = \"%s\"]".formatted(name, empty))).click();
        } else {
            manager.driver.findElement(By.xpath("//select[@name='%s']/option[. = \"%s\"]".formatted(name, option))).click();
        }
    }

    private void attachPhoto(String path){
        if(path == null  || path.isEmpty()){
            return;
        }
        manager.driver.findElement(By.name("photo")).sendKeys(Paths.get(path).toAbsolutePath().toString());
    }

    private void openNewContactPage() {
        if (!isElementPresent(By.name("submit"))) {
            click(By.linkText("add new"));
        }
    }

    public int getCount() {
        openHomePage();
        return manager.driver.findElements(By.name("selected[]")).size(); //возвращает размер коллекции найденных эл-ов
    }

    private void submitContactCreation() {
        click(By.name("submit"));
    }

    private void selectContact(ContactData contact) {
        click(By.cssSelector("input[id='%s']".formatted(contact.id())));
    }

    private void initContactModification(ContactData contact) {
        click(By.xpath("//a[@href='edit.php?id=%s']".formatted(contact.id())));
    }

    private void submitContactModification() {
        click(By.name("update"));
    }

    private void removeSelectedContact() {
        click(By.name("delete"));
    }

    private void selectGroup(GroupData group) {
        new Select(manager.driver.findElement(By.name("new_group"))).selectByValue(group.id());
    }

    private void addContactToGroup() {
        click(By.name("add"));
    }

    private void removeContactFromGroup() {
        click(By.name("remove"));
    }

    private void returnToHomePage() {
        click(By.linkText("home page"));
    }

    private void returnToSelectedGroupPage(GroupData group) {
        click(By.cssSelector("a[href='./?group=%s']".formatted(group.id())));
    }

    public String getPhonesMainPage(ContactData contact) {
        openHomePage();
        return manager.driver.findElement(By.xpath(
                "//input[@id='%s']/../../td[6]".formatted(contact.id()))).getText();
    }

    public Map<String, String> getPhonesMainPage() {
        var result = new HashMap<String, String>();
        var rows = manager.driver.findElements(By.name("entry")); //все строки с контактами
        for(var row : rows) {
            var id =  row.findElement(By.tagName("input")).getAttribute("id");
            var phones = row.findElements(By.tagName("td")).get(5).getText();
            result.put(id, phones);
        }
        return result;
    }

    public List<String> getPhonesEditPage(ContactData contact) {
        openHomePage();
        initContactModification(contact);
        return Stream.of("home", "mobile", "work")
                .map(name -> manager.driver.findElement(By.name(name)).getAttribute("value"))
                .toList();
    }

    public String getEmailsMainPage(ContactData contact) {
        openHomePage();
        var emails = manager.driver.findElement(By.xpath(
                "//input[@id='%s']/../../td[5]".formatted(contact.id())))
                .findElements(By.tagName("a"));
        return emails.stream()
                .map(WebElement::getText)
                .filter(text -> !text.isEmpty())
                .collect(Collectors.joining("\n"));
    }

    public List<String> getEmailsEditPage(ContactData contact) {
        openHomePage();
        initContactModification(contact);
        return Stream.of("email", "email2", "email3")
                .map(name -> manager.driver.findElement(By.name(name)).getAttribute("value"))
                .toList();
    }

    public String getAddressMainPage(ContactData contact) {
        openHomePage();
        return manager.driver.findElement(By.xpath(
                "//input[@id='%s']/../../td[4]".formatted(contact.id()))).getText();
    }

    public String getAddressEditPage(ContactData contact) {
        openHomePage();
        initContactModification(contact);
        return manager.driver.findElement(By.name("address")).getText();
    }
}
