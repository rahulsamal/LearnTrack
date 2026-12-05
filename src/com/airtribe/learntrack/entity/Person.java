package com.airtribe.learntrack.entity;

public class Person {

    private Long id;

    private String firstName;

    private String lastName;

    private String email;

    public Person(Long id, String firstName, String lastName, String email) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
