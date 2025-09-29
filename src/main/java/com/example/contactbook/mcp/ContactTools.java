package com.example.contactbook.mcp;

import com.example.contactbook.model.Contact;
import com.example.contactbook.service.ContactService;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ContactTools {

    private final ContactService contactService;

    public ContactTools(ContactService contactService) {
        this.contactService = contactService;
    }

    @Tool(name = "list-contacts", description = "Retrieve the full list of contacts with User Name, Email, and Phone Number.")
    public List<Contact> listContacts() {
        return contactService.getAllContacts();
    }

    @Tool(name = "get-phone-by-name", description = "Fetch the phone number for a given user name.")
    public Map<String, String> getPhoneByName(@ToolParam String name) {
        return contactService.getContactByName(name)
                .map(c -> Map.of("name", c.getName(), "phone", c.getPhone()))
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}


