package com.prodaja.controller;

import com.prodaja.dto.impl.PravnoLiceDto;
import com.prodaja.service.PravnoLiceServis;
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
@RequestMapping("/api/pravno-lice")
public class PravnoLiceController {

    private final PravnoLiceServis servis;

    public PravnoLiceController(PravnoLiceServis servis) {
        this.servis = servis;
    }

    @GetMapping
    @Operation(summary = "Vraca sva pravna lica")
    public ResponseEntity<List<PravnoLiceDto>> getAll() {
        return new ResponseEntity<>(servis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca pravno lice po ID-u")
    public ResponseEntity<PravnoLiceDto> getById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(servis.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @PostMapping
    @Operation(summary = "Kreira novo pravno lice")
    public ResponseEntity<PravnoLiceDto> create(@Valid @RequestBody PravnoLiceDto dto) {
        try {
            return new ResponseEntity<>(servis.create(dto), HttpStatus.CREATED);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @PutMapping("/{id}")
    @Operation(summary = "Azurira postojece pravno lice")
    public ResponseEntity<PravnoLiceDto> update(@PathVariable Long id, @Valid @RequestBody PravnoLiceDto dto) {
        try {
            dto.setId(id);
            return new ResponseEntity<>(servis.update(dto), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brise pravno lice")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servis.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
