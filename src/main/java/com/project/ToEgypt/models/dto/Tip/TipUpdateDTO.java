package com.project.ToEgypt.models.dto.Tip;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TipUpdateDTO {

    @NotNull(message = "ID is required for update")
    private Long id;

    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(min = 10, message = "Content must be at least 10 characters long")
    private String content;

    private String points;

    private Integer displayOrder;

    private Long categoryId;
}
