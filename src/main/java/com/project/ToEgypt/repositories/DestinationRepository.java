package com.project.ToEgypt.repositories;

import com.project.ToEgypt.models.Entities.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DestinationRepository extends JpaRepository<Destination, Long> {

    List<Destination> findTop3ByOrderByIdDesc();
}
