package org.example.homework;

import java.util.Arrays;

public class PersonInfo {
    private String firstName;
    private String lastName;
    private String mail;
    private String[] phoneNumber;

    public PersonInfo() {
        this.phoneNumber = new String[3];
    }

    public PersonInfo(String firstName, String lastName, String mail) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.mail = mail;
        this.phoneNumber = new String[3];
    }

    public void addPhoneNumber(String number) {
        for (int i = 0; i < this.phoneNumber.length; i++) {
            if (this.phoneNumber[i] == null) {
                this.phoneNumber[i] = number;
                System.out.printf("Successfully added number %s.\n", number);
                return;
            }
        }
        System.out.println("Maximum 3 numbers are allowed.");
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getMail() {
        return mail;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public String[] getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return "PersonInfo{" +
                "firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", mail='" + mail + '\'' +
                ", phoneNumber=" + Arrays.toString(phoneNumber) +
                "}\n";
    }
}
