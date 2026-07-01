package com.prodaja.controller;

import com.prodaja.dto.impl.KupacDto;
import com.prodaja.service.KupacServis;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/kupac")
public class KupacController {

    private final KupacServis servis;

    public KupacController(KupacServis servis) {
        this.servis = servis;
    }

    @GetMapping
    @Operation(summary = "Vraca sve kupce (pravna i fizicka lica)")
    public ResponseEntity<List<KupacDto>> getAll() {
        return new ResponseEntity<>(servis.findAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Vraca kupca po ID-u")
    public ResponseEntity<KupacDto> getById(@PathVariable Long id) {
        try {
            return new ResponseEntity<>(servis.findById(id), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Brise kupca")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        servis.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
