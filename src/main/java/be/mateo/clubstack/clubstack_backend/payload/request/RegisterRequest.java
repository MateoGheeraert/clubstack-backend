package be.mateo.clubstack.clubstack_backend.payload.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Date;

public class RegisterRequest {

    @NotBlank(message = "firstname is required")
    private String first_name;

    @NotBlank(message = "lastname is required")
    private String last_name;

    @NotBlank(message = "email is required")
    @Email(message = "email format is not valid")
    private String email;

    @NotBlank(message = "password is required")
    private String password;

    public @NotBlank(message = "firstname is required") String getFirst_name() {
        return first_name;
    }

    public void setFirst_name(@NotBlank(message = "firstname is required") String first_name) {
        this.first_name = first_name;
    }

    public @NotBlank(message = "lastname is required") String getLast_name() {
        return last_name;
    }

    public void setLast_name(@NotBlank(message = "lastname is required") String last_name) {
        this.last_name = last_name;
    }

    public @NotBlank(message = "email is required") @Email(message = "email format is not valid") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "email is required") @Email(message = "email format is not valid") String email) {
        this.email = email;
    }

    public @NotBlank(message = "password is required") String getPassword() {
        return password;
    }

    public void setPassword(@NotBlank(message = "password is required") String passwordHash) {
        this.password = passwordHash;
    }
}
