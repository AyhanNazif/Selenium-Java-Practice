package org.example.models;

public enum UserLogin {

    STANDARD_USER("standard_user"),
    PASSWORD("secret_sauce");

    private final String value;

    UserLogin(String value) {
        this.value = value;
    }

    public String getValue() {
        return this.value;
    }
}
