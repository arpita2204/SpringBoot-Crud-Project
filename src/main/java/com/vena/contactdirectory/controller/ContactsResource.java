package com.vena.contactdirectory.controller;

import com.vena.contactdirectory.dto.contact.ContactCreateDTO;
import com.vena.contactdirectory.dto.contact.ContactResponseDTO;
import com.vena.contactdirectory.service.ContactService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/contacts")
@RequiredArgsConstructor
public class ContactsResource {

    private final ContactService contactService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ContactResponseDTO createContact(@Valid @RequestBody ContactCreateDTO dto) {
        return contactService.createContact(dto);
    }

    @GetMapping
    public List<ContactResponseDTO> getAll() {
        return contactService.listAll();
    }

    @GetMapping("/{id}")
    public ContactResponseDTO getById(@PathVariable Long id) {
        return contactService.getById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id) {
        contactService.deleteContact(id);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ContactResponseDTO updateById(@PathVariable Long id, @Valid @RequestBody ContactCreateDTO dto) {
        return contactService.updateContact(id, dto);
    }

}
