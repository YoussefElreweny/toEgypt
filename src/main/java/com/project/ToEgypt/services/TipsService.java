package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Entities.Tip;
import com.project.ToEgypt.models.Entities.TipCategory;
import com.project.ToEgypt.models.dto.Tip.TipCategoryDetailsDTO;
import com.project.ToEgypt.models.dto.Tip.TipCategorySummaryDTO;
import com.project.ToEgypt.models.dto.Tip.TipDTO;
import com.project.ToEgypt.models.dto.Tip.TipCreateDTO;
import com.project.ToEgypt.models.dto.Tip.TipUpdateDTO;
import com.project.ToEgypt.repositories.TipCategoryRepository;
import com.project.ToEgypt.repositories.TipRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipsService {

    private final TipCategoryRepository tipCategoryRepository;
    private final TipRepository tipRepository;

    public TipsService(TipCategoryRepository tipCategoryRepository, TipRepository tipRepository) {
        this.tipCategoryRepository = tipCategoryRepository;
        this.tipRepository = tipRepository;
    }

    public List<TipCategorySummaryDTO> getAllCategories() {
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

    public TipCategoryDetailsDTO getCategoryById(Long id) {
        TipCategory category = tipCategoryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return mapToDetailsDTO(category);
    }

    private TipCategoryDetailsDTO mapToDetailsDTO(TipCategory category) {
        TipCategoryDetailsDTO dto = new TipCategoryDetailsDTO();
        dto.setId(category.getId());
        dto.setTitle(category.getTitle());
        dto.setDescription(category.getDescription());
        dto.setSlug(category.getSlug());
        dto.setIcon(category.getIcon());
        dto.setSummary(category.getSummary());
        dto.setImportantNote(category.getImportantNote());

        dto.setTips(
                category.getTips()
                        .stream()
                        .map(tip -> {
                            TipDTO tipDTO = new TipDTO();
                            tipDTO.setId(tip.getId());
                            tipDTO.setTitle(tip.getTitle());
                            tipDTO.setContent(tip.getContent());
                            if (tip.getPoints() != null && !tip.getPoints().isEmpty()) {
                                tipDTO.setPoints(List.of(tip.getPoints().split(";")));
                            }
                            tipDTO.setDisplayOrder(tip.getDisplayOrder());
                            return tipDTO;
                        })
                        .toList());

        return dto;
    }

    public TipCategoryDetailsDTO getCategoryBySlug(String slug) {
        TipCategory category = tipCategoryRepository.findBySlug(slug)
                .orElseThrow(() -> new RuntimeException("Category not found"));

        return mapToDetailsDTO(category);
    }

    // Admin CRUD operations
    public void createTip(TipCreateDTO dto) {
        TipCategory category = tipCategoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Tip tip = new Tip();
        tip.setTitle(dto.getTitle());
        tip.setContent(dto.getContent());
        tip.setPoints(dto.getPoints());
        tip.setDisplayOrder(dto.getDisplayOrder());
        tip.setCategory(category);

        tipRepository.save(tip);
    }

    public boolean updateTip(TipUpdateDTO dto) {
        Optional<Tip> tipOpt = tipRepository.findById(dto.getId());
        if (tipOpt.isEmpty()) {
            return false;
        }

        Tip tip = tipOpt.get();
        if (dto.getTitle() != null) {
            tip.setTitle(dto.getTitle());
        }
        if (dto.getContent() != null) {
            tip.setContent(dto.getContent());
        }
        if (dto.getDisplayOrder() != null) {
            tip.setDisplayOrder(dto.getDisplayOrder());
        }
        if (dto.getPoints() != null) {
            tip.setPoints(dto.getPoints());
        }
        if (dto.getCategoryId() != null) {
            TipCategory category = tipCategoryRepository.findById(dto.getCategoryId())
                    .orElseThrow(() -> new RuntimeException("Category not found"));
            tip.setCategory(category);
        }

        tipRepository.save(tip);
        return true;
    }

    public boolean deleteTip(Long id) {
        if (!tipRepository.existsById(id)) {
            return false;
        }
        tipRepository.deleteById(id);
        return true;
    }

}
