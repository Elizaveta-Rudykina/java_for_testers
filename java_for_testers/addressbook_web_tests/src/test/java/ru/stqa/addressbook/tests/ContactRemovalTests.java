package ru.stqa.addressbook.tests;

import ru.stqa.addressbook.model.ContactData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.stqa.addressbook.model.GroupData;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ContactRemovalTests extends TestBase {

    @Test
    void canRemoveContact() {
        if(app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withBaseData(
                    "", "Eren", "Grigorievich", "Egar",
                    "Demon island", "none", "none", "none",
                    "07", "July", "1990"));
        }
        List<ContactData> oldContacts = app.hbm().getContactList();
        int index = new Random().nextInt(oldContacts.size());
        app.contacts().removeContact(oldContacts.get(index));
        List<ContactData> newContacts = app.hbm().getContactList();
        List<ContactData> expectedList = new ArrayList<>(oldContacts);
        expectedList.remove(index);
        Assertions.assertEquals(expectedList, newContacts);
    }

    @Test
    void canRemoveContactFromGroup() {
        if (app.hbm().isAddressInGroupsEmpty()) {
            app.hbm().createGroup(new GroupData("", "group name", "group header", "group footer"));
            app.contacts().createContact(new ContactData().withFirstAndLastNames("Elisabeth", "Chapman"),
                    app.hbm().getGroupList().getFirst());
        }
        var group = app.hbm().getGroupsWithContacts().getFirst();
        var oldRelated = app.hbm().getContactsInGroup(group);
        app.contacts().removeContact(oldRelated.getFirst(), group);
        var newRelated = app.hbm().getContactsInGroup(group);
        Assertions.assertEquals(oldRelated.size() - 1, newRelated.size());
    }
}
