package ru.stqa.addressbook.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.stqa.addressbook.model.ContactData;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ContactInfoTests extends TestBase{

    @Test
    void comparePhonesForOneContact() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "egar/eren@eden.com", "","egar3.eren@eden.com",
                    "none", "07", "July", "1990"));
        }
        var contact = app.hbm().getContactList().getFirst();
        var phones = app.contacts().getPhonesMainPage(contact);
        var expected = Stream.of(contact.homePhone(), contact.mobilePhone(), contact.workPhone())
                .filter(s -> s != null && !s.isEmpty())
                .map(s -> s.replaceAll("[\\s()-]", ""))
                .collect(Collectors.joining("\n"));
        Assertions.assertEquals(expected, phones);
    }

    @Test
    void comparePhonesForAllContacts() {
        if (app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "egar/eren@eden.com", "","egar3.eren@eden.com",
                    "none", "07", "July", "1990"));
        }
        var contacts = app.hbm().getContactList();
        var expected = contacts.stream().collect(Collectors.toMap(ContactData::id, contact ->
                Stream.of(contact.homePhone(), contact.mobilePhone(), contact.workPhone())
                        .filter(s -> s != null && !s.isEmpty())
                        .map(s -> s.replaceAll("[\\s()-]", ""))
                        .collect(Collectors.joining("\n"))
        ));
        var phones = app.contacts().getPhonesMainPage();
        Assertions.assertEquals(expected, phones);
    }

    @Test
    void comparePhonesOnMainAndEditPages() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "egar/eren@eden.com", "","egar3.eren@eden.com",
                    "none", "07", "July", "1990"));
        }
        var contact = app.hbm().getContactList().getFirst();
        var mainPhones = app.contacts().getPhonesMainPage(contact)
                .replace("\n", "");

        var editPhones = app.contacts().getPhonesEditPage(contact)
                .replaceAll("[\\s()-]", "");
        Assertions.assertEquals(mainPhones, editPhones);
    }

    @Test
    void compareEmailOnMainAndEditPages() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "egar/eren@eden.com", "","egar3.eren@eden.com",
                    "none", "07", "July", "1990"));
        }
        var contact = app.hbm().getContactList().getFirst();
        var mainEmails = app.contacts().getEmailsMainPage(contact)
                .replace("\n", "");

        var editEmails = app.contacts().getEmailsEditPage(contact)
                .replaceAll("[\\s()-]", "");
        Assertions.assertEquals(mainEmails, editEmails);
    }
}
