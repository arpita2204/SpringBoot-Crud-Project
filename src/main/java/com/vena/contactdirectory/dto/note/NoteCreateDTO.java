package com.vena.contactdirectory.dto.note;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

//@Getter
//@Setter
public class NoteCreateDTO {

    @NotBlank
    @Size(max = 500)
    private String noteText;

    @NotBlank
    @Email
    private String createdBy;

    public @NotBlank @Size(max = 500) String getNoteText() {
        return noteText;
    }

    public void setNoteText(@NotBlank @Size(max = 500) String noteText) {
        this.noteText = noteText;
    }

    public @NotBlank @Email String getCreatedBy() {
        return createdBy;
    }

    public void setCreatedBy(@NotBlank @Email String createdBy) {
        this.createdBy = createdBy;
    }
}
