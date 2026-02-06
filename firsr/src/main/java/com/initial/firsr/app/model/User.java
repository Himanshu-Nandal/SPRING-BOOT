package com.initial.firsr.app.model;

// POJO Class -> Plain Old Java Objects -> class that does not extend any other class or interface
public class User {
    private int id;
    private String name;
    private String email;

    public User(int id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
}
// Jackson is a starter lib tht converts jason->java objs vise versa, this is also called serialization dn de serialization.
// so to convert java obj to jason, jackson needs access to the private fields of the obj, which is done by setters and getters
// jackson is part of spring boot framework , hence can say frame nahi hota to khud obj->jason karna padta
