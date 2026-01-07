package com.project.ToEgypt.repositories;

import com.project.ToEgypt.models.Entities.Attraction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttractionRepository extends JpaRepository<Attraction, Long> {

    List<Attraction> findTop3ByOrderByIdDesc();
}

