package com.project.ToEgypt.models.dto.Tip;


import lombok.Data;

@Data
public class TipResponseDTO {

    private String category; // Visa, Security, Health, Transport, etc.
    private String content;
}
