package com.vena.contactdirectory.repository;

import com.vena.contactdirectory.entities.Contact;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContactRepository  extends JpaRepository<Contact, Long> {
    boolean existsByEmailIgnoreCase(String email);
}
