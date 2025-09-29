package com.example.contactbook.service;

import com.example.contactbook.model.Contact;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class ContactService {

    private final List<Contact> contacts;

    public ContactService(ObjectMapper objectMapper) throws IOException {
        ClassPathResource resource = new ClassPathResource("contacts.json");
        if (!resource.exists()) {
            this.contacts = Collections.emptyList();
            return;
        }
        this.contacts = objectMapper.readValue(resource.getInputStream(), new TypeReference<List<Contact>>() {});
    }

    public List<Contact> getAllContacts() {
        return contacts;
    }

    public Optional<Contact> getContactByName(String name) {
        if (name == null) {
            return Optional.empty();
        }
        return contacts.stream()
                .filter(c -> name.equalsIgnoreCase(c.getName()))
                .findFirst();
    }
}


