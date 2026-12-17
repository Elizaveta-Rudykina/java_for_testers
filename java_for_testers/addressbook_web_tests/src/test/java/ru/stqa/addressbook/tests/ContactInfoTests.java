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
        var mainPhones = app.contacts().getPhonesMainPage(contact);
        var editPhones = app.contacts().getPhonesEditPage(contact);
        var expected = editPhones.stream()
                .filter(s -> s != null && !s.isEmpty())
                .map(s -> s.replaceAll("[\\s()-]", ""))
                .collect(Collectors.joining("\n"));
        Assertions.assertEquals(expected, mainPhones);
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
        var mainEmails = app.contacts().getEmailsMainPage(contact);
        var editEmails = app.contacts().getEmailsEditPage(contact);
        var expected = editEmails.stream()
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.joining("\n"));
        Assertions.assertEquals(expected, mainEmails);
    }

    @Test
    void compareAddressOnMainAndEditPages() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "egar/eren@eden.com", "","egar3.eren@eden.com",
                    "none", "07", "July", "1990"));
        }
        var contact = app.hbm().getContactList().getFirst();
        var mainAddress = app.contacts().getAddressMainPage(contact);
        var editAddress = app.contacts().getAddressEditPage(contact);
        Assertions.assertEquals(editAddress, mainAddress);
    }
}
