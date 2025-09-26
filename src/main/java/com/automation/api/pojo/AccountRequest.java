package com.automation.api.pojo;

/**
 * POJO for account creation API request, using builder pattern.
 */
public class AccountRequest {
    private String firstName;
    private String middleInitial;
    private String lastName;
    private String email;
    private String password;

    private AccountRequest(Builder builder) {
        this.firstName = builder.firstName;
        this.middleInitial = builder.middleInitial;
        this.lastName = builder.lastName;
        this.email = builder.email;
        this.password = builder.password;
    }

    public String getFirstName() { return firstName; }
    public String getMiddleInitial() { return middleInitial; }
    public String getLastName() { return lastName; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private String firstName;
        private String middleInitial;
        private String lastName;
        private String email;
        private String password;

        public Builder firstName(String firstName) { this.firstName = firstName; return this; }
        public Builder middleInitial(String middleInitial) { this.middleInitial = middleInitial; return this; }
        public Builder lastName(String lastName) { this.lastName = lastName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder password(String password) { this.password = password; return this; }
        public AccountRequest build() { return new AccountRequest(this); }
    }
}
