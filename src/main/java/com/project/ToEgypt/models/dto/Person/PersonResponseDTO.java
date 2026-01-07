package com.project.ToEgypt.models.dto.Person;

import lombok.Data;

@Data
public class PersonResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String mobileNumber;
    private String role;
}
