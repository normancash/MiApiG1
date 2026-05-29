package org.example.miapig1.controller;

import org.example.miapig1.model.Tarea;
import org.example.miapig1.service.ServiceTarea;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/tarea")
public class ControllerTarea {

    private final ServiceTarea service;

    public ControllerTarea(ServiceTarea service) {
        this.service = service;
    }

    @GetMapping("/all")
    public ResponseEntity<List<Tarea>> getAll(){
        return ResponseEntity.ok(
                service.getAll()
        );
    }

    @PostMapping("/create")
    public ResponseEntity<Tarea> insert(@RequestBody Tarea tarea)
    {
       return ResponseEntity.ok(service.save(tarea));
    }

    @PutMapping("/update")
    public ResponseEntity<Tarea> update(@RequestBody Tarea tarea){
        Tarea t = service.getById(tarea.getId());
        t.setDescripcion(tarea.getDescripcion());
        t.setTitulo(tarea.getTitulo());
        t.setCompletado(tarea.isCompletado());
        return ResponseEntity.ok(service.save(t));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/get/{id}")
    public ResponseEntity<Tarea> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(service.getById(id));
    }

}
