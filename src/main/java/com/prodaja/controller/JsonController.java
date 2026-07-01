package com.prodaja.controller;

import com.prodaja.dto.impl.PiceDto;
import com.prodaja.service.JsonExportServis;
import io.swagger.v3.oas.annotations.Operation;
import java.util.List;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/json")
public class JsonController {

    private final JsonExportServis servis;

    public JsonController(JsonExportServis servis) {
        this.servis = servis;
    }

    @PostMapping("/export/pica")
    @Operation(summary = "Izvozi sva pica u JSON fajl")
    public ResponseEntity<Map<String, String>> izveziPica() {
        try {
            return new ResponseEntity<>(Map.of("fajl", servis.izveziPica()), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @PostMapping("/export/racuni")
    @Operation(summary = "Izvozi sve racune u JSON fajl")
    public ResponseEntity<Map<String, String>> izveziRacune() {
        try {
            return new ResponseEntity<>(Map.of("fajl", servis.izveziRacune()), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, e.getMessage());
        }
    }

    @GetMapping("/import/pica")
    @Operation(summary = "Ucitava pica iz JSON fajla")
    public ResponseEntity<List<PiceDto>> ucitajPica() {
        try {
            return new ResponseEntity<>(servis.ucitajPica(), HttpStatus.OK);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, e.getMessage());
        }
    }
}
