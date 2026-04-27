package org.example;

import java.util.List;

public class UserProfile {
    private String firstName;
    private String lastName;
    private int age;
    private String email;
    private List hobbies;           // raw type warning
    private boolean active;

    // INTENTIONALLY MISSING: constructor -- tests "Generate constructor" command
    // INTENTIONALLY MISSING: getters/setters -- tests "Generate getter/setter" commands
    // INTENTIONALLY MISSING: toString -- tests "Generate toString" command
    // INTENTIONALLY MISSING: equals/hashCode -- tests "Generate equals and hashCode" command

    public void printInfo() {
        String unused = "this is never used";   // unused variable warning
        System.out.println(firstName + " " + lastName);
    }

    public Object getFirstHobby() {
        List rawList = hobbies;                 // raw type warning
        return rawList.get(0);
    }

    public void setHobbies(Object obj) {
        this.hobbies = (List) obj;              // unchecked cast warning
    }
}
