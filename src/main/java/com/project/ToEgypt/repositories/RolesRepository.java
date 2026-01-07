package com.project.ToEgypt.repositories;


import com.project.ToEgypt.models.Entities.Roles;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RolesRepository extends JpaRepository<Roles,Integer> {

    Optional<Roles> getByRoleName(String roleName); // safer
}
