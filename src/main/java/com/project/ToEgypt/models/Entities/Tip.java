package com.project.ToEgypt.models.Entities;

import com.project.ToEgypt.models.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@EqualsAndHashCode(callSuper = false)
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Tip extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title; // Visa on Arrival
    private int displayOrder; // 1, 2, 3...
    @Column(columnDefinition = "TEXT")
    private String content; // Full explanation
    private String points; // Semicolon separated

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "category_id", referencedColumnName = "id")
    private TipCategory category;
}