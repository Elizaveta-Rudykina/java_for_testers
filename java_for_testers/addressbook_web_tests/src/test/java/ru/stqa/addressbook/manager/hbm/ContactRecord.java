package ru.stqa.addressbook.manager.hbm;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "addressbook")
public class ContactRecord {

    @Id
    public int id;

    public String firstname;
    public String middlename;
    public String lastname;
    public String address;
    public String home;
    public String mobile;
    public String work;
    public String email;
    public String email2;
    public String email3;
    public String homepage;
    public Integer bday;
    public String bmonth;
    public String byear;

    public String nickname = "";
    public String company = "";
    public String title = "";
    public String fax = "";

    public ContactRecord() {}

    public ContactRecord(int id, String firstname, String middlename, String lastname,
                         String address, String home, String mobile, String work,
                         String email, String email2, String email3, String homepage,
                         Integer bday, String bmonth, String byear) {
        this.id = id;
        this.firstname = firstname;
        this.middlename = middlename;
        this.lastname = lastname;
        this.address = address;
        this.home = home;
        this.mobile = mobile;
        this.work = work;
        this.email = email;
        this.email2 = email2;
        this.email3 = email3;
        this.homepage = homepage;
        this.bday = bday;
        this.bmonth = bmonth;
        this.byear = byear;
    }
}
