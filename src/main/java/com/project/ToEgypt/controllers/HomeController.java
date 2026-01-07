package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.Entities.Contact;
import com.project.ToEgypt.models.Response;
import com.project.ToEgypt.models.dto.Contact.ContactCreateDTO;
import com.project.ToEgypt.services.ContactService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@Slf4j
@RestController
@RequestMapping("/api")

public class HomeController {

    private ContactService contactService;

    public HomeController(ContactService contactService) {
        this.contactService = contactService;
    }

    @PostMapping("/saveMsg")
    public ResponseEntity<Response> contact(
            @RequestBody @Valid ContactCreateDTO dto
    ) {

        contactService.saveContactMsg(dto);

        Response response = new Response();
        response.setStatusCode("200");
        response.setStatusMsg("Message saved successfully");
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .header("isMsgSaved","true")
                .body(response);
    }
}