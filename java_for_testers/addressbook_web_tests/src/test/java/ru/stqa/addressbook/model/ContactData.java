package ru.stqa.addressbook.model;

public record ContactData(
        String id,
        String firstName,
        String middleName,
        String lastName,
        String photo,
        String address,
        String homePhone,
        String mobilePhone,
        String workPhone,
        String email,
        String email2,
        String email3,
        String homepage,
        String birthDay,
        String birthMonth,
        String birthYear,
        String group) {

    public ContactData() {
        this("", "", "", "", "", "", "",
                "", "", "", "", "", "",
                "", "", "", "");
    }

    public ContactData withRecordData(String id, String firstName, String middleName, String lastName,
                                      String address, String homePhone, String mobilePhone, String workPhone,
                                      String email, String email2, String email3, String homepage, String birthDay,
                                      String birthMonth, String birthYear) {
        return new ContactData(id, firstName, middleName, lastName, this.photo,
                address, homePhone, mobilePhone, workPhone, email, email2, email3, homepage, birthDay,
                birthMonth, birthYear, this.group);
    }
    public ContactData withBaseData(String id, String firstName, String middleName, String lastName,
                                    String address, String mobilePhone, String email, String homepage, String birthDay,
                                    String birthMonth, String birthYear) {
        return new ContactData(id, firstName, middleName, lastName, this.photo, address,
                this.homePhone, mobilePhone, this.workPhone, email, this.email2, this.email3, homepage,
                birthDay, birthMonth, birthYear, this.group);
    }
    public ContactData withId(String id) {
        return new ContactData(id, this.firstName, this.middleName, this.lastName, this.photo, this.address,
                this.workPhone, this.mobilePhone, this.workPhone, this.email, this.email2, this.email3,
                this.homepage, this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withPhoto(String photo) {
        return new ContactData(this.id, this.firstName, this.middleName, this.lastName, photo, this.address,
                this.homePhone, this.mobilePhone, this.workPhone, this.email, this.email2, this.email3,
                this.homepage, this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withFullName(String firstName, String middleName, String lastName) {
        return new ContactData(this.id, firstName, middleName, lastName, this.photo, this.address,
                this.homePhone, this.mobilePhone, this.workPhone, this.email, this.email2, this.email3,
                this.homepage, this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withFirstAndLastNames(String firstName, String lastName) {
        return new ContactData(this.id, firstName, middleName, lastName, this.photo, this.address,
                this.homePhone, this.mobilePhone, this.workPhone, this.email, this.email2, this.email3,
                this.homepage, this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withHomePhone(String homePhone) {
        return new ContactData(this.id, this.firstName, this.middleName, this.lastName, this.photo, this.address,
                homePhone, this.mobilePhone, this.workPhone, this.email, this.email2, this.email3, this.homepage,
                this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withMobilePhone(String mobilePhone) {
        return new ContactData(this.id, this.firstName, this.middleName, this.lastName, this.photo, this.address,
                this.homePhone, mobilePhone, this.workPhone, this.email, this.email2, this.email3,
                this.homepage, this.birthDay, this.birthMonth, this.birthYear, this.group);
    }

    public ContactData withWorkPhone(String workPhone) {
        return new ContactData(this.id, this.firstName, this.middleName, this.lastName, this.photo, this.address,
                this.homePhone, this.mobilePhone, workPhone, this.email, this.email2, this.email3, this.homepage,
                this.birthDay, this.birthMonth, this.birthYear, this.group);
    }
}
