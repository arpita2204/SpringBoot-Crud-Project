package com.vena.contactdirectory.dto.contact;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
public class ContactCreateDTO {

@NotBlank(message = "First name is required")
@Size(max = 50,message="First name must not exceed 50 characters")
private String firstName;

@NotBlank(message = "Last name is required")
@Size(max = 50,message="Last name must not exceed 50 characters")
private String lastName;

@NotBlank(message = "Email is required")
@Size(max = 50,message="Email must not exceed 50 characters")
private String email;

@NotBlank(message = "Phone number is required")
@Size(max = 15,message="Phone number must not exceed 15 characters")
private String phoneNumber;

    public @NotBlank(message = "First name is required") @Size(max = 50, message = "First name must not exceed 50 characters") String getFirstName() {
        return firstName;
    }

    public void setFirstName(@NotBlank(message = "First name is required") @Size(max = 50, message = "First name must not exceed 50 characters") String firstName) {
        this.firstName = firstName;
    }

    public @NotBlank(message = "Last name is required") @Size(max = 50, message = "Last name must not exceed 50 characters") String getLastName() {
        return lastName;
    }

    public void setLastName(@NotBlank(message = "Last name is required") @Size(max = 50, message = "Last name must not exceed 50 characters") String lastName) {
        this.lastName = lastName;
    }

    public @NotBlank(message = "Phone number is required") @Size(max = 15, message = "Phone number must not exceed 15 characters") String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(@NotBlank(message = "Phone number is required") @Size(max = 15, message = "Phone number must not exceed 15 characters") String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public @NotBlank(message = "Email is required") @Size(max = 50, message = "Email must not exceed 50 characters") String getEmail() {
        return email;
    }

    public void setEmail(@NotBlank(message = "Email is required") @Size(max = 50, message = "Email must not exceed 50 characters") String email) {
        this.email = email;
    }
}
