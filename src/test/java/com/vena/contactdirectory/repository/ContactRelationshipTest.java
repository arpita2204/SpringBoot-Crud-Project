package com.vena.contactdirectory.repository;


import com.vena.contactdirectory.entities.Contact;
import com.vena.contactdirectory.entities.ContactNote;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import static org.assertj.core.api.Assertions.assertThat;


@DataJpaTest
public class ContactRelationshipTest {

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private ContactNoteRepository noteRepository;

    @Test
    void deleteContactCascade() {
        Contact contact = new Contact();
      contact.setFirstName("John");
      contact.setLastName("Doe");
      contact.setEmail("john@test.com");
        contact.setPhoneNumber("123-456-7890");
      ContactNote note = new ContactNote();
      note.setNoteText("This is a test note");
      note.setCreatedBy("admin@test.com");

      contact.addNote(note);
      contactRepository.save(contact);

      assertThat(noteRepository.count()).isEqualTo(1);

      contactRepository.delete(contact);

       assertThat(noteRepository.count()).isEqualTo(0);
    }

    @Test
    void orphanRemoval_removingNoteDeletesRow() {

        Contact contact = new Contact();
        contact.setFirstName("Jane");
        contact.setLastName("Smith");
        contact.setEmail("jane@test.com");
        contact.setPhoneNumber("123-456-7890");
        ContactNote note = new ContactNote();
        note.setNoteText("Note 1");
        note.setCreatedBy("admin@test.com");

        contact.addNote(note);
        contactRepository.save(contact);

        Long noteId = note.getId();

        contact.removeNote(note);
        contactRepository.save(contact);
        contactRepository.flush();
        assertThat(noteRepository.findById(noteId)).isEmpty();


         // <-- force orphan removal

    }

}
