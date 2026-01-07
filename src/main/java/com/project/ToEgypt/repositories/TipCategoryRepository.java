package com.project.ToEgypt.repositories;

import com.project.ToEgypt.models.Entities.TipCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TipCategoryRepository extends JpaRepository<TipCategory, Long> {

    Optional<TipCategory> findBySlug(String slug);

}
