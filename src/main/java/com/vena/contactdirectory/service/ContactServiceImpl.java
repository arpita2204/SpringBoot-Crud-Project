package com.vena.contactdirectory.service;

import com.vena.contactdirectory.dto.contact.*;
import com.vena.contactdirectory.dto.note.*;
import com.vena.contactdirectory.entities.Contact;
import com.vena.contactdirectory.entities.ContactNote;
import com.vena.contactdirectory.repository.ContactNoteRepository;
import com.vena.contactdirectory.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class ContactServiceImpl implements ContactService {

    private final ContactRepository contactRepository;
    private final ContactNoteRepository noteRepository;


    @Override
    public ContactResponseDTO createContact(ContactCreateDTO dto) {

        if (contactRepository.existsByEmailIgnoreCase(dto.getEmail())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }

        Contact contact = new Contact();
        contact.setFirstName(dto.getFirstName());
        contact.setLastName(dto.getLastName());
        contact.setEmail(dto.getEmail());


        contact.setPhoneNumber(dto.getPhoneNumber());

        contact.setCreatedAt(LocalDateTime.now());

        contactRepository.save(contact);

        return mapContact(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public ContactResponseDTO getById(Long id) {

        Contact contact = contactRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));

        return mapContact(contact);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContactResponseDTO> listAll() {

        return contactRepository.findAll()
                .stream()
                .map(this::mapContact)
                .toList();
    }



    @Override
    public ContactResponseDTO updateContact(Long id, ContactCreateDTO contactCreateDTO) {

        Contact contact = contactRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));

        contact.setFirstName(contactCreateDTO.getFirstName());
        contact.setLastName(contactCreateDTO.getLastName());


        contact.setPhoneNumber(contactCreateDTO.getPhoneNumber());

        return mapContact(contact);
    }

    @Override
    public void deleteContact(Long id) {

        Contact contact = contactRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));

        contactRepository.delete(contact);
    }



    @Override
    public NoteResponseDTO addNote(Long contactId, NoteCreateDTO dto) {

        Contact contact = contactRepository.findById(contactId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found"));

        ContactNote note = new ContactNote();
        note.setNoteText(dto.getNoteText());
        note.setCreatedBy(dto.getCreatedBy());
        note.setCreatedAt(LocalDateTime.now());


      //  note.setContact(contact);
        contact.addNote(note);
        noteRepository.save(note);
        return mapNote(note);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NoteResponseDTO> listNotes(Long contactId) {
        return noteRepository.findByContactIdOrderByCreatedAtDesc(contactId).stream()
                .map(this::mapNote)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<NoteResponseDTO> getNotes(Long contactId) {

        if (!contactRepository.existsById(contactId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Contact not found");
        }

        return noteRepository
                .findByContactIdOrderByCreatedAtDesc(contactId)
                .stream()
                .map(this::mapNote)
                .toList();
    }

    @Override
    public void deleteNote(Long contactId, Long noteId) {

        ContactNote note = noteRepository.findById(noteId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Note not found"));

        if (!note.getContact().getId().equals(contactId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Note does not belong to this contact");
        }

        noteRepository.delete(note);
    }



    private ContactResponseDTO mapContact(Contact contact) {
        return new ContactResponseDTO(
                contact.getId(),
                contact.getFirstName(),
                contact.getLastName(),
                contact.getEmail(),


                contact.getPhoneNumber(),

                contact.getCreatedAt()
        );
    }

    private NoteResponseDTO mapNote(ContactNote note) {
        return new NoteResponseDTO(
                note.getId(),
                note.getNoteText(),
                note.getCreatedBy(),
                note.getCreatedAt()
        );
    }
}