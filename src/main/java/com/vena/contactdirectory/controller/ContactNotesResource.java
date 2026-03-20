package com.vena.contactdirectory.controller;


import com.vena.contactdirectory.dto.note.*;
        import com.vena.contactdirectory.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

        import java.util.List;

@RestController
@RequestMapping("/api/contacts/{contactId}/notes")
@RequiredArgsConstructor
public class ContactNotesResource {

    private final ContactService contactService;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public NoteResponseDTO addNote(
            @PathVariable Long contactId,
            @Valid @RequestBody NoteCreateDTO dto) {

        return contactService.addNote(contactId, dto);
    }


    @GetMapping
    public List<NoteResponseDTO> getNotes(
            @PathVariable Long contactId) {

        return contactService.listNotes(contactId);
    }

    // =========================
    // DELETE NOTE
    // =========================
    @DeleteMapping("/{noteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteNote(
            @PathVariable Long contactId,
            @PathVariable Long noteId) {

        contactService.deleteNote(contactId, noteId);
    }
}
