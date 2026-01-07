package com.project.ToEgypt.models.dto.Tip;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TipCreateDTO {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @NotBlank(message = "Content is required")
    @Size(min = 10, message = "Content must be at least 10 characters long")
    private String content;

    private String points;

    @NotNull(message = "Display order is required")
    private Integer displayOrder;

    @NotNull(message = "Category ID is required")
    private Long categoryId;
}
