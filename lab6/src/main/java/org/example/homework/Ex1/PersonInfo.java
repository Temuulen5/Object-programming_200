package org.example.homework.Ex1;

public class PersonInfo {
    private String name;
    private String email;
    private String phoneNumber;

    public PersonInfo() {
    }

    public PersonInfo(String name) {
        this.name = name;
    }

    public PersonInfo(String name, String email) {
        this(name);
        this.email = email;
    }

    public PersonInfo(String name, String email, String phoneNumber) {
        this(name, email);
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public String toString() {
        return "PersonInfo{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                '}';
    }
}
