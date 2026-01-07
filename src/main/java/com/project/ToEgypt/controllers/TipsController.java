package com.project.ToEgypt.controllers;

import com.project.ToEgypt.models.dto.Tip.TipCategoryDetailsDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategorySummaryDTO;
import com.project.ToEgypt.services.TipsService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/tips")
public class TipsController {

    private final TipsService tipsService;

    public TipsController(TipsService tipsService) {
        this.tipsService = tipsService;
    }

    @GetMapping("/categories")
    public List<TipCategorySummaryDTO> getAllCategories() {
        return tipsService.getAllCategories();
    }

    @GetMapping("/categories/{slug}")
    public TipCategoryDetailsDTO getCategory(@PathVariable String slug) {
        return tipsService.getCategoryBySlug(slug);
    }

    @GetMapping("/categories/id/{id}")
    public TipCategoryDetailsDTO getCategoryById(@PathVariable Long id) {
        return tipsService.getCategoryById(id);
    }

}
