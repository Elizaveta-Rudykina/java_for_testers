package ru.stqa.addressbook.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.stqa.addressbook.model.ContactData;

import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ContactInfoTests extends TestBase{

    @Test
    void testPhonesForOneContact() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "none", "none", "07", "July", "1990"));
        }
        var contact = app.hbm().getContactList().getFirst();
        var phones = app.contacts().getPhones(contact);
        var expected = Stream.of(contact.homePhone(), contact.mobilePhone(), contact.workPhone())
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.joining("\n"));
        Assertions.assertEquals(expected, phones);
    }

    @Test
    void testPhonesForAllContacts() {
        if (app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withRecordData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "5743752", "none", "6456423",
                    "none", "none", "07", "July", "1990"));
        }
        var contacts = app.hbm().getContactList();
        var expected = contacts.stream().collect(Collectors.toMap(ContactData::id, contact ->
                Stream.of(contact.homePhone(), contact.mobilePhone(), contact.workPhone())
                        .filter(s -> s != null && !s.isEmpty())
                        .collect(Collectors.joining("\n"))
        ));
        var phones = app.contacts().getPhones();
        Assertions.assertEquals(expected, phones);
    }
}
