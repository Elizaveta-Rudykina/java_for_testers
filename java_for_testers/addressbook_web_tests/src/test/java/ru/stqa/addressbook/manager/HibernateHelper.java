package ru.stqa.addressbook.manager;

import io.qameta.allure.Step;
import ru.stqa.addressbook.manager.hbm.ContactRecord;
import ru.stqa.addressbook.manager.hbm.GroupRecord;
import ru.stqa.addressbook.model.ContactData;
import ru.stqa.addressbook.model.GroupData;
import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;

import java.util.List;
import java.util.stream.Collectors;

public class HibernateHelper extends HelperBase {

    private final SessionFactory sessionFactory;

    public HibernateHelper(ApplicationManager manager) {
        super(manager);
        sessionFactory = new HibernatePersistenceConfiguration("addressbook")
                .managedClass(GroupRecord.class)
                .managedClass(ContactRecord.class)
                .jdbcUrl("jdbc:mysql://localhost/addressbook?zeroDateTimeBehavior=CONVERT_TO_NULL")
                .jdbcCredentials("root", "")
                .createEntityManagerFactory();
    }


    //ГРУППЫ
    public void createGroup(GroupData groupData) {
        sessionFactory.inSession(session -> {
            session.getTransaction().begin();
            session.persist(convert(groupData));
            session.getTransaction().commit();
        });
    }

    @Step
    public List<GroupData> getGroupList() {
        return convertGroupList(sessionFactory.fromSession(session ->
                session.createQuery("from GroupRecord", GroupRecord.class).list()));
    } //используется язык OQL(Object Query Language)

    static List<GroupData> convertGroupList(List<GroupRecord> records) {
        return records.stream()
                .map(HibernateHelper::convert)
                .collect(Collectors.toList());
    }
    private static GroupData convert(GroupRecord record) {
        return new GroupData(String.valueOf(record.id), record.name, record.header, record.footer);
    }

    private static GroupRecord convert(GroupData data) {
        var id = data.id();
        if(id.equals("")) {
            id = "0";
        }
        return new GroupRecord(Integer.parseInt(id), data.name(), data.header(), data.footer());
    }

    public long getGroupCount() {
      return sessionFactory.fromSession(session ->
                session.createQuery("select count (*) from GroupRecord", Long.class).getSingleResult());
    }


    //КОНТАКТЫ
    public void createContact(ContactData contactData) {
        sessionFactory.inSession(session -> {
            session.getTransaction().begin();
            session.persist(convert(contactData));
            session.getTransaction().commit();
        });
    }

    public List<ContactData> getContactList() {
        return sessionFactory.fromSession(session ->
                converContactList(session.createQuery("from ContactRecord", ContactRecord.class).list())
        ); //ковертация внутри сессии, пока сессия открыта и может получить все данные контакта
    }

    static List<ContactData> converContactList(List<ContactRecord> records) {
        return records.stream()
                .map(HibernateHelper::convert)
                .collect(Collectors.toList());
    }

    private static ContactData convert(ContactRecord record) {
        var bday = (record.bday == null || record.bday == 0) ? "" : String.valueOf(record.bday);
        var bmonth = (record.bmonth == null || record.bmonth.equals("-")) ? "" : record.bmonth;

        return new ContactData().withRecordData(
                String.valueOf(record.id), record.firstname, record.middlename,
                record.lastname, record.address, record.home, record.mobile, record.work, record.email,
                record.email2, record.email3, record.homepage, bday, bmonth, record.byear);
    }

    private static ContactRecord convert(ContactData data) {
        var id = (data.id().isEmpty() ? 0 : Integer.parseInt(data.id()));
        Integer birthDay = (data.birthDay().isEmpty()) ? null : Integer.parseInt(data.birthDay());

        return new ContactRecord(id, data.firstName(), data.middleName(), data.lastName(),
                data.address(), data.homePhone(), data.mobilePhone(), data.workPhone(), data.email(),
                data.email2(), data.email3(), data.homepage(), birthDay, data.birthMonth(), data.birthYear());
    }

    public List<ContactData> getContactsInGroup(GroupData group) {
        return sessionFactory.fromSession(session ->
                converContactList(session.find(GroupRecord.class, group.id()).contacts)
        );
    }

    public List<GroupData> getGroupsWithContacts() {
        return sessionFactory.fromSession(session ->
                convertGroupList(session.createQuery("from GroupRecord g where size(g.contacts) > 0",
                        GroupRecord.class).list()));
    }

    public long getContactCount() {
        return sessionFactory.fromSession(session ->
                session.createQuery("select count (*) from ContactRecord", Long.class).getSingleResult());
    }


    //КОНТАКТЫ В ГРУППАХ
    public boolean isAddressInGroupsEmpty() {
        return sessionFactory.fromSession(session ->
                session.createQuery(
                        "select count(*) from GroupRecord g where size(g.contacts) > 0", Long.class)
                        .getSingleResult() == 0L);
    }

    public boolean isContactInGroup(ContactData contact, GroupData group) {
        Long count = sessionFactory.fromSession(session ->
                session.createQuery(
                        "select count(*) from GroupRecord g join g.contacts c "
                                + "where g.id = :groupId and c.id = :contactId", Long.class)
                        .setParameter("groupId", group.id())
                        .setParameter("contactId", contact.id())
                        .getSingleResult());
        return count > 0L;
    }
}
