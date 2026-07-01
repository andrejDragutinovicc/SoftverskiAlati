package com.prodaja.controller;

import com.prodaja.dto.impl.RacunDto;
import com.prodaja.service.RacunServis;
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
@RequestMapping("/api/racun")
public class RacunController {

    private final RacunServis servis;

    public RacunController(RacunServis servis) {
        this.servis = servis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve racune")
    public ResponseEntity<List<RacunDto>> getAll() {
        return new ResponseEntity<>(servis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca racun po ID-u")
    public ResponseEntity<RacunDto> getById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(servis.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira novi racun")
    public ResponseEntity<RacunDto> create(@Valid @RequestBody RacunDto dto) {
        try {
            return new ResponseEntity<>(servis.create(dto), HttpStatus.CREATED);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azurira postojeci racun")
    public ResponseEntity<RacunDto> update(@PathVariable Long id, @Valid @RequestBody RacunDto dto) {
        try {
            dto.setId(id);
            return new ResponseEntity<>(servis.update(dto), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brise racun")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servis.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
