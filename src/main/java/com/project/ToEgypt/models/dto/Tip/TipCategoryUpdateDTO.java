package com.project.ToEgypt.models.dto.Tip;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class TipCategoryUpdateDTO {

    @NotNull(message = "ID is required for update")
    private Long id;

    @Size(max = 100, message = "Title cannot exceed 100 characters")
    private String title;

    @Size(min = 10, message = "Description must be at least 10 characters long")
    private String description;

    @Size(max = 100, message = "Slug cannot exceed 100 characters")
    private String slug;

    private String icon;
    private String summary;
    private String importantNote;
}
