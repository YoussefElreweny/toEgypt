package com.project.ToEgypt.models.dto.Tip;

import lombok.Data;

@Data
public class TipCategorySummaryDTO {
    private Long id;
    private String title;
    private String description;
    private String slug;
    private String icon;
    private String summary;
}
