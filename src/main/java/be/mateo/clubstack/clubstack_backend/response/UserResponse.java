package be.mateo.clubstack.clubstack_backend.response;

import be.mateo.clubstack.clubstack_backend.model.User;

import java.util.UUID;

public class UserResponse {
    private UUID id;
    private String email;
    private String passwordHash;
    private String first_name;
    private String last_name;
    private String phone;

    public UserResponse(UUID id,String email, String password_hash, String first_name, String last_name, String phone) {
        this.id = id;
        this.email = email;
        this.passwordHash = password_hash;
        this.first_name = first_name;
        this.last_name = last_name;
        this.phone = phone;
    }

    public UserResponse(User user) {
        this.id = user.getId();
        this.email = user.getEmail();
        this.passwordHash = user.getPasswordHash();
        this.first_name = user.getFirst_name();
        this.last_name = user.getLast_name();
        this.phone = user.getPhone();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String password_hash) {
        this.passwordHash = passwordHash;
    }

    public String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(String first_name) {
        this.first_name = first_name;
    }

    public String getLast_name() {
        return last_name;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
