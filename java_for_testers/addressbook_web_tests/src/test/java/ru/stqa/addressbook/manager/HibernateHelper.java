package ru.stqa.addressbook.manager;

import ru.stqa.addressbook.manager.hbm.GroupRecord;
import ru.stqa.addressbook.model.GroupData;
import org.hibernate.SessionFactory;
import org.hibernate.jpa.HibernatePersistenceConfiguration;
import ru.stqa.addressbook.tests.TestBase;

import java.util.ArrayList;
import java.util.List;

public class HibernateHelper extends HelperBase {

    private SessionFactory sessionFactory;

    public HibernateHelper(ApplicationManager manager) {
        super(manager);
        sessionFactory = new HibernatePersistenceConfiguration("addressbook")
                .managedClass(GroupRecord.class)
                //.managedClass(Author.class)
                .jdbcUrl("jdbc:mysql://localhost/addressbook")
                .jdbcCredentials("root", "")
                .createEntityManagerFactory();
    }

    public List<GroupData> getGroupList() {
        return convertList(sessionFactory.fromSession(session ->
                session.createQuery("from GroupRecord", GroupRecord.class).list()));
    } //используется язык OQL(Object Query Language)

    static List<GroupData> convertList(List<GroupRecord> records) {
        List<GroupData> result = new ArrayList<>();
        for(var record : records) {
            result.add(convert(record));
        }
        return result;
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

    public void createGroup(GroupData groupData) {
        sessionFactory.inSession(session -> {
                session.getTransaction().begin();
                session.persist(convert(groupData));
                session.getTransaction().commit();
        });
    }
}
