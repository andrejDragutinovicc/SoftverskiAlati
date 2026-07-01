package com.prodaja.controller;

import com.prodaja.dto.impl.ProdavacDto;
import com.prodaja.service.ProdavacServis;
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
@RequestMapping("/api/prodavac")
public class ProdavacController {

    private final ProdavacServis servis;

    public ProdavacController(ProdavacServis servis) {
        this.servis = servis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve prodavce")
    public ResponseEntity<List<ProdavacDto>> getAll() {
        return new ResponseEntity<>(servis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca prodavca po ID-u")
    public ResponseEntity<ProdavacDto> getById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(servis.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira novog prodavca")
    public ResponseEntity<ProdavacDto> create(@Valid @RequestBody ProdavacDto dto) {
        return new ResponseEntity<>(servis.create(dto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azurira postojeceg prodavca")
    public ResponseEntity<ProdavacDto> update(@PathVariable Long id, @Valid @RequestBody ProdavacDto dto) {
        dto.setId(id);
        return new ResponseEntity<>(servis.update(dto), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brise prodavca")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servis.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
