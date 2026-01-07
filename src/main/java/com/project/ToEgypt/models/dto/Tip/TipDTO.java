package com.project.ToEgypt.models.dto.Tip;

import lombok.Data;
import java.util.List;

@Data
public class TipDTO {
    private Long id;
    private String title;
    private String content;
    private List<String> points;
    private int displayOrder;
}
