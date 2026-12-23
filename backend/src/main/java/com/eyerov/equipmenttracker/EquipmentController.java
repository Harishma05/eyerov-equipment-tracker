package com.eyerov.equipmenttracker;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController {
    private final EquipmentRepository repository;
    private final EquipmentEvents events;

    public EquipmentController(EquipmentRepository repository, EquipmentEvents events) {
        this.repository = repository;
        this.events = events;
    }

    @GetMapping
    public List<Equipment> list() { return repository.findAll(); }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Equipment create(@Valid @RequestBody EquipmentRequest request) {
        Equipment saved = repository.save(new Equipment(request.name(), request.type(), request.status()));
        events.broadcast("created", saved);
        return saved;
    }

    @PutMapping("/{id}")
    public Equipment update(@PathVariable Long id, @Valid @RequestBody EquipmentRequest request) {
        Equipment item = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found"));
        item.update(request.name(), request.type(), request.status());
        Equipment saved = repository.save(item);
        events.broadcast("updated", saved);
        return saved;
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        Equipment item = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Equipment not found"));
        repository.delete(item);
        events.broadcast("deleted", item);
    }

    public record EquipmentRequest(@NotBlank @Size(max = 120) String name,
                                   @NotBlank @Size(max = 80) String type,
                                   @NotBlank @Size(max = 40) String status) {}
}
