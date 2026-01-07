package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Entities.Contact;
import com.project.ToEgypt.models.dto.Contact.ContactCreateDTO;
import com.project.ToEgypt.repositories.ContactRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactService {
    private ContactRepository contactRepository;

    public ContactService(ContactRepository contactRepository) {
        this.contactRepository = contactRepository;
    }

    public Contact saveContactMsg(ContactCreateDTO dto) {

        Contact contact = new Contact();

        contact.setName(dto.getName());
        contact.setEmail(dto.getEmail());
        contact.setMessage(dto.getMessage());
        contact.setNationality(dto.getNationality());
        contact.setType(dto.getType());

        return contactRepository.save(contact);
    }

    public List<Contact> getAllMsg() {
        return contactRepository.findAll();
    }

    public boolean deleteMsg(long id) {
        if (contactRepository.existsById(id)) {
            contactRepository.deleteById(id);
            return true;
        } else
            return false;
    }
}
