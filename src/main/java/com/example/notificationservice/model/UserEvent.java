package com.example.notificationservice.events;

public class UserEvent {
    private String operation;
    private String email;
    private Integer age;

    public UserEvent() {
    }

    public UserEvent(String operation, String email, Integer age) {
        this.operation = operation;
        this.email = email;
        this.age = age;
    }

    public String getOperation() {
        return operation;
    }

    public void setOperation(String operation) {
        this.operation = operation;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }
}