package org.example.miapig1.repository;

import org.example.miapig1.model.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface RepositoryTarea extends
        JpaRepository<Tarea, UUID>
{
}
