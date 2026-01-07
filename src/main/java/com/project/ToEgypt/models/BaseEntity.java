package com.project.ToEgypt.models;

import jakarta.persistence.MappedSuperclass;
import lombok.Data;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

@Data
@MappedSuperclass
public class BaseEntity {

    @JsonIgnore
    private LocalDateTime createdAt;
    @JsonIgnore
    private String createdBy;
    @JsonIgnore
    private LocalDateTime updatedAt;
    @JsonIgnore
    private String updatedBy;

}
