package ru.stqa.addressbook.tests;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.stqa.addressbook.model.ContactData;
import ru.stqa.addressbook.model.GroupData;

public class ContactsInGroupsTests extends TestBase{

    @BeforeEach
    public void haveAnyContactAndGroup() {
        if (app.hbm().getContactCount() == 0) {
            app.hbm().createContact(new ContactData().withFirstAndLastNames("Alex", "Vause"));
        }
        if (app.hbm().getGroupCount() == 0) {
            app.hbm().createGroup(new GroupData("", "group name", "group header", "group footer"));
        }
    }

    @Test
    void canAddContactToGroup() {
        var contact = app.hbm().getContactList().getFirst();
        var group =  app.hbm().getGroupList().getFirst();

        if(app.hbm().isContactInGroup(contact, group)) {
            app.contacts().removeContactFromGroup(contact, group);
        }
        var oldRelated = app.hbm().getContactsInGroup(group);
        app.contacts().addContactToGroup(contact, group);
        var newRelated = app.hbm().getContactsInGroup(group);
        Assertions.assertEquals(oldRelated.size() + 1, newRelated.size());
    }

    @Test
    void canRemoveContactFromGroup() {
        var contact = app.hbm().getContactList().getFirst();
        var group =  app.hbm().getGroupList().getFirst();

        if(!app.hbm().isContactInGroup(contact, group)) {
            app.contacts().addContactToGroup(contact, group);
        }
        var oldRelated = app.hbm().getContactsInGroup(group);
        app.contacts().removeContactFromGroup(contact, group);
        var newRelated = app.hbm().getContactsInGroup(group);
        Assertions.assertEquals(oldRelated.size() - 1, newRelated.size());
    }
}
