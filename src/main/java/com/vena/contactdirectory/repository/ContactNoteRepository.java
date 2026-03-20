package com.vena.contactdirectory.repository;

import com.vena.contactdirectory.entities.ContactNote;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ContactNoteRepository extends JpaRepository<ContactNote, Long> {

List<ContactNote> findByContactIdOrderByCreatedAtDesc(Long contactId);
}

