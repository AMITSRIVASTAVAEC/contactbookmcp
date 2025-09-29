package com.example.contactbook.web;

import com.example.contactbook.model.Contact;
import com.example.contactbook.service.ContactService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/contacts")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }

    @GetMapping
    public List<Contact> getAllContacts() {
        return contactService.getAllContacts();
    }

    @GetMapping("/{name}/phone")
    public ResponseEntity<?> getPhoneByName(@PathVariable String name) {
        return contactService.getContactByName(name)
                .<ResponseEntity<?>>map(c -> ResponseEntity.ok(Map.of("name", c.getName(), "phone", c.getPhone())))
                .orElseGet(() -> ResponseEntity.status(404).body(Map.of("error", "User not found")));
    }
}


