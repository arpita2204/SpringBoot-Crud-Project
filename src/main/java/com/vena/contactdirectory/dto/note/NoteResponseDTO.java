package com.vena.contactdirectory.dto.note;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

//@Getter
@AllArgsConstructor
public class NoteResponseDTO {
    private Long id;
    private String noteText;
    private String createdBy;
    private LocalDateTime createdAt;


    public Long getId() {
        return id;
    }

    public String getNoteText() {
        return noteText;
    }

    public String getCreatedBy() {
        return createdBy;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
