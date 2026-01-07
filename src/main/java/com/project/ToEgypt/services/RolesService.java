package com.project.ToEgypt.services;

import com.project.ToEgypt.models.Entities.Roles;
import com.project.ToEgypt.repositories.RolesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RolesService {

    private final RolesRepository rolesRepository;

    @Autowired
    public RolesService(RolesRepository rolesRepository) {
        this.rolesRepository = rolesRepository;
    }

    public Roles createRole(Roles role) {
        return rolesRepository.save(role);
    }

    public List<Roles> getAllRoles() {
        return rolesRepository.findAll();
    }

    public Optional<Roles> getRoleById(int id) {
        return rolesRepository.findById(id);
    }

    public Optional<Roles> getRoleByName(String roleName) {
        return rolesRepository.getByRoleName(roleName);
    }

    public Roles updateRole(int id, Roles updatedRole) {
        return rolesRepository.findById(id)
                .map(role -> {
                    role.setRoleName(updatedRole.getRoleName());
                    return rolesRepository.save(role);
                })
                .orElseThrow(() -> new RuntimeException("Role not found with id " + id));
    }

    public void deleteRole(int id) {
        if (!rolesRepository.existsById(id)) {
            throw new RuntimeException("Role not found with id " + id);
        }
        rolesRepository.deleteById(id);
    }
}
