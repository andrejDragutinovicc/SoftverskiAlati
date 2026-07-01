package com.prodaja.controller;

import com.prodaja.dto.impl.StrucnaSpremaDto;
import com.prodaja.service.StrucnaSpremaServis;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/strucna-sprema")
public class StrucnaSpremaController {

    private final StrucnaSpremaServis servis;

    public StrucnaSpremaController(StrucnaSpremaServis servis) {
        this.servis = servis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve strucne spreme")
    public ResponseEntity<List<StrucnaSpremaDto>> getAll() {
        return new ResponseEntity<>(servis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca strucnu spremu po ID-u")
    public ResponseEntity<StrucnaSpremaDto> getById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(servis.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira novu strucnu spremu")
    public ResponseEntity<StrucnaSpremaDto> create(@Valid @RequestBody StrucnaSpremaDto dto) {
        return new ResponseEntity<>(servis.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azurira postojecu strucnu spremu")
    public ResponseEntity<StrucnaSpremaDto> update(@PathVariable Long id, @Valid @RequestBody StrucnaSpremaDto dto) {
        dto.setId(id);
        return new ResponseEntity<>(servis.update(dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brise strucnu spremu")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servis.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
