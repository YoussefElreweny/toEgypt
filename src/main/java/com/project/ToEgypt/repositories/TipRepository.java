package com.project.ToEgypt.repositories;

import com.project.ToEgypt.models.Entities.Tip;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipRepository extends JpaRepository<Tip,Long> {
}
