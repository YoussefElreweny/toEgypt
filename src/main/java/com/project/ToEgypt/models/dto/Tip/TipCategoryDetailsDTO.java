package com.project.ToEgypt.models.dto.Tip;

import lombok.Data;
import java.util.List;

@Data
public class TipCategoryDetailsDTO {
    private Long id;
    private String title;
    private String description;
    private String slug;
    private String icon;
    private String summary;
    private String importantNote;
    private List<TipDTO> tips;
}
