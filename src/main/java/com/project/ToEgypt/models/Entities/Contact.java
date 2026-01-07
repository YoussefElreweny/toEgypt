package com.project.ToEgypt.models.Entities;

import com.project.ToEgypt.models.BaseEntity;
import com.project.ToEgypt.models.enums.InquiryType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Contact extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    private String message;
    private String nationality;
    @Enumerated(EnumType.STRING)
    private InquiryType type;
}
