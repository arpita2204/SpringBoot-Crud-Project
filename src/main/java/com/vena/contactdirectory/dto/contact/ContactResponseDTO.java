package com.vena.contactdirectory.dto.contact;


import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

//@Getter
@AllArgsConstructor
public class ContactResponseDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private LocalDateTime createdAt;

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
