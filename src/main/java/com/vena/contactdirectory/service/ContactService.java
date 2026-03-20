package com.vena.contactdirectory.service;

import com.vena.contactdirectory.dto.contact.ContactCreateDTO;
import com.vena.contactdirectory.dto.contact.ContactResponseDTO;
import com.vena.contactdirectory.dto.note.NoteCreateDTO;
import com.vena.contactdirectory.dto.note.NoteResponseDTO;

import java.util.List;

public interface ContactService {


    ContactResponseDTO createContact(ContactCreateDTO contactCreateDTO);
    ContactResponseDTO getById(Long id);

    List<ContactResponseDTO> listAll();

    ContactResponseDTO updateContact(Long id, ContactCreateDTO contactCreateDTO);

    void deleteContact(Long id);

    NoteResponseDTO addNote(Long contactId, NoteCreateDTO noteCreateDTO);

    List<NoteResponseDTO> listNotes(Long contactId);

    void deleteNote(Long contactId, Long noteId);
}

