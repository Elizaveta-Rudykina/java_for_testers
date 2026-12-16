package ru.stqa.addressbook.tests;

import org.junit.jupiter.api.Test;
import ru.stqa.addressbook.common.CommonFunctions;
import ru.stqa.addressbook.model.ContactData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import ru.stqa.addressbook.model.GroupData;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;


public class ContactCreationTests extends TestBase {

    public static List<ContactData> contactProvider() {
        var result = new ArrayList<ContactData>(List.of(
                new ContactData().withFullName("Eren", "Grigorievich", "Egar"),
                new ContactData().withFirstAndLastNames("Elisabeth", "Chapman"),
                new ContactData().withPhoto(CommonFunctions.randomPath("src/test/resources/images")),
                new ContactData()));

        String json = "";
        try{
            json = Files.readString(Paths.get("contacts.json"));
        } catch (IOException e) {
            System.err.println("Данные не прочитаны из файла contacts.json: " + e.getMessage());
        }
        ObjectMapper mapper = new ObjectMapper();
        List<ContactData> value = mapper.readValue(json, new TypeReference<>() {});
        result.addAll(value);
        return result;
    }

    @ParameterizedTest
    @MethodSource("contactProvider")
    void canCreateMultiplyContacts(ContactData contact) {
        List<ContactData> oldContacts = app.hbm().getContactList();
        app.contacts().createContact(contact);
        List<ContactData> newContacts = app.hbm().getContactList();
        Comparator<ContactData> compareById = (o1, o2) -> {
            return Integer.compare(Integer.parseInt(o1.id()), Integer.parseInt(o2.id()));
        };
        newContacts.sort(compareById);
        List<ContactData> expectedList = new ArrayList<>(oldContacts);
        expectedList.add(new ContactData().withRecordData(
                newContacts.getLast().id(), contact.firstName(), contact.middleName(), contact.lastName(),
                contact.address(), contact.homePhone(), contact.mobilePhone(), contact.workPhone(),
                contact.email(), contact.email2(), contact.email3(), contact.homepage(),
                contact.birthDay(), contact.birthMonth(), contact.birthYear()));
        expectedList.sort(compareById);
        Assertions.assertEquals(expectedList, newContacts);
    }

    @Test
    void canCreateContactInGroup() {
        ContactData contact = new ContactData()
                .withFirstAndLastNames("Elisabeth", "Chapman")
                .withPhoto(CommonFunctions.randomPath("src/test/resources/images"));

        if (app.hbm().getGroupCount() == 0) {
            app.hbm().createGroup(new GroupData("", "group name", "group header", "group footer"));
        }
        var group = app.hbm().getGroupList().getFirst();
        var oldRelated = app.hbm().getContactsInGroup(group);
        app.contacts().createContact(contact, group);
        var newRelated = app.hbm().getContactsInGroup(group);
        Assertions.assertEquals(oldRelated.size() + 1, newRelated.size());
    }
}
