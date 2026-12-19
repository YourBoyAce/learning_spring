package com.spring.learning.rest.User;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class User {
    private int id;

    @Size(min = 3, max = 50, message = "Name should have min of 2 characters and max of 50 characters")
    private String name;

    @Past(message = "Birth Date should be in the past")
    private LocalDate brithDate;

    public User(int id, String name, LocalDate brithDate) {
        super();
        this.id = id;
        this.name = name;
        this.brithDate = brithDate;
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

    public LocalDate getBrithDate() {
        return brithDate;
    }

    public void setBrithDate(LocalDate brithDate) {
        this.brithDate = brithDate;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", name=" + name + ", dob=" + brithDate + "]";
    }

}
