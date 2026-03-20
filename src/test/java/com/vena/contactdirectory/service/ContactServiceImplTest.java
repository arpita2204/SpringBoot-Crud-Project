package com.vena.contactdirectory.service;


import com.vena.contactdirectory.dto.contact.ContactCreateDTO;
import com.vena.contactdirectory.dto.contact.ContactResponseDTO;
import com.vena.contactdirectory.dto.note.NoteCreateDTO;
import com.vena.contactdirectory.entities.Contact;
import com.vena.contactdirectory.entities.ContactNote;
import com.vena.contactdirectory.repository.ContactNoteRepository;
import com.vena.contactdirectory.repository.ContactRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
public class ContactServiceImplTest {

    @Mock
    private ContactRepository contactRepository;

    @Mock
    private ContactNoteRepository noteRepository;

    @InjectMocks
    private ContactServiceImpl contactService;

    private Contact contact;

    @BeforeEach
    void setUp() {
        contact = new Contact();
        contact.setId(1L);
        contact.setFirstName("John");
        contact.setLastName("Doe");
        contact.setEmail("john@test.com");
    }

    @Test
    void createContact_Success() {
        ContactCreateDTO dto = new ContactCreateDTO();
        dto.setFirstName("John");
        dto.setLastName("Doe");
        dto.setEmail("john@test.com");

        when(contactRepository.existsByEmailIgnoreCase(dto.getEmail())).thenReturn(false);

        when(contactRepository.save(any(Contact.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ContactResponseDTO response = contactService.createContact(dto);
        assertThat(response.getEmail()).isEqualTo("john@test.com");
        verify(contactRepository).save(any(Contact.class));
    }

    @Test
    void createContact_duplicateEmail_shouldThrowConflict() {
        ContactCreateDTO dto = new ContactCreateDTO();

        dto.setEmail("john@test.com");

        when(contactRepository.existsByEmailIgnoreCase(dto.getEmail())).thenReturn(true);

        assertThatThrownBy(() -> contactService.createContact(dto))
                .isInstanceOf(ResponseStatusException.class)
                .extracting("status")
                .isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    void addNote_Success() {
        NoteCreateDTO dto = new NoteCreateDTO();
        dto.setNoteText("This is a test note");
        dto.setCreatedBy("admin@test.com");

        when(contactRepository.findById(1L)).thenReturn(Optional.of(contact));

        var response = contactService.addNote(1L, dto);
        assertThat(response.getNoteText()).isEqualTo("This is a test note");
        assertThat(contact.getNotes()).hasSize(1);
    }

    @Test
    void deleteNote_wrongContact_shouldThrow404(){
        Contact otherContact = new Contact();
        otherContact.setId(2L);

        ContactNote note = new ContactNote();
        note.setId(10L);
        note.setContact(otherContact);

        when(noteRepository.findById(10L))
                .thenReturn(Optional.of(note));

        assertThatThrownBy(() ->
                contactService.deleteNote(1L, 10L))
                .isInstanceOf(ResponseStatusException.class)
                .extracting("status")
                .isEqualTo(HttpStatus.NOT_FOUND);
    }
    }
