package org.example.miapig1.service;

import org.example.miapig1.model.Tarea;
import org.example.miapig1.repository.RepositoryTarea;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceTarea {

    private final RepositoryTarea repo;


    public ServiceTarea(RepositoryTarea repo) {
        this.repo = repo;
    }

    public List<Tarea> getAll() {
        return repo.findAll();
    }

    public Tarea getById(UUID id){
        return repo.findById(id).orElseThrow(
          ()->new RuntimeException("No se encontro la tarea,con el id:" + id)
        );
    }
    public Tarea save(Tarea tarea) {
        return repo.save(tarea);
    }

    public void delete(UUID id) {
        repo.deleteById(id);
    }


}
