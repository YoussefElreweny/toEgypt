package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Entities.TipCategory;
import com.project.ToEgypt.models.dto.Tip.TipCategoryCreateDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategoryUpdateDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategorySummaryDTO;
import com.project.ToEgypt.repositories.TipCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipCategoryService {

    private final TipCategoryRepository tipCategoryRepository;

    public TipCategoryService(TipCategoryRepository tipCategoryRepository) {
        this.tipCategoryRepository = tipCategoryRepository;
    }

    public List<TipCategorySummaryDTO> getAllTipCategories() {
        return tipCategoryRepository.findAll()
                .stream()
                .map(category -> {
                    TipCategorySummaryDTO dto = new TipCategorySummaryDTO();
                    dto.setId(category.getId());
                    dto.setTitle(category.getTitle());
                    dto.setDescription(category.getDescription());
                    dto.setSlug(category.getSlug());
                    dto.setIcon(category.getIcon());
                    dto.setSummary(category.getSummary());
                    return dto;
                })
                .toList();
    }

    public void createTipCategory(TipCategoryCreateDTO dto) {
        TipCategory category = new TipCategory();
        category.setTitle(dto.getTitle());
        category.setDescription(dto.getDescription());
        category.setSlug(dto.getSlug());
        category.setIcon(dto.getIcon());
        category.setSummary(dto.getSummary());
        category.setImportantNote(dto.getImportantNote());
        tipCategoryRepository.save(category);
    }

    public boolean updateTipCategory(TipCategoryUpdateDTO dto) {
        Optional<TipCategory> categoryOpt = tipCategoryRepository.findById(dto.getId());
        if (categoryOpt.isEmpty()) {
            return false;
        }

        TipCategory category = categoryOpt.get();
        if (dto.getTitle() != null) {
            category.setTitle(dto.getTitle());
        }
        if (dto.getDescription() != null) {
            category.setDescription(dto.getDescription());
        }
        if (dto.getSlug() != null) {
            category.setSlug(dto.getSlug());
        }
        if (dto.getIcon() != null) {
            category.setIcon(dto.getIcon());
        }
        if (dto.getSummary() != null) {
            category.setSummary(dto.getSummary());
        }
        if (dto.getImportantNote() != null) {
            category.setImportantNote(dto.getImportantNote());
        }

        tipCategoryRepository.save(category);
        return true;
    }

    public boolean deleteTipCategory(Long id) {
        if (!tipCategoryRepository.existsById(id)) {
            return false;
        }
        tipCategoryRepository.deleteById(id);
        return true;
    }
}
