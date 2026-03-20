package com.vena.contactdirectory.dto.contact;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
public class ContactUpdateDTO {

    @NotBlank(message = "First name is required")
    @Size(max = 50,message="First name must not exceed 50 characters")
    private String firstName;


    @NotBlank(message = "Last name is required")
    @Size(max = 50, message = "Last name must not exceed 50 characters")
    private String lastName;

    @NotBlank(message = "Phone number is required")
    @Size(max = 20, message = "Phone must not exceed 20 characters")
    private String phone;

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

    public @NotBlank(message = "Phone number is required") @Size(max = 20, message = "Phone must not exceed 20 characters") String getPhone() {
        return phone;
    }

    public void setPhone(@NotBlank(message = "Phone number is required") @Size(max = 20, message = "Phone must not exceed 20 characters") String phone) {
        this.phone = phone;
    }
}
