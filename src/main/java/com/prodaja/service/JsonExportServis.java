package com.prodaja.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.prodaja.dto.impl.PiceDto;
import com.prodaja.dto.impl.RacunDto;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JsonExportServis {

    private final ObjectMapper objectMapper;
    private final PiceServis piceServis;
    private final RacunServis racunServis;
    private final String exportDir;

    public JsonExportServis(ObjectMapper objectMapper, PiceServis piceServis, RacunServis racunServis,
                            @Value("${app.json.export-dir:json-export}") String exportDir) {
        this.objectMapper = objectMapper;
        this.piceServis = piceServis;
        this.racunServis = racunServis;
        this.exportDir = exportDir;
    }

    public String izveziPica() throws IOException {
        List<PiceDto> pica = piceServis.findAll();
        return upisi("pica.json", pica);
    }

    public String izveziRacune() throws IOException {
        List<RacunDto> racuni = racunServis.findAll();
        return upisi("racuni.json", racuni);
    }

    public List<PiceDto> ucitajPica() throws IOException {
        File file = Path.of(exportDir, "pica.json").toFile();
        PiceDto[] niz = objectMapper.readValue(file, PiceDto[].class);
        return List.of(niz);
    }

    private String upisi(String imeFajla, Object podaci) throws IOException {
        Path dir = Path.of(exportDir);
        Files.createDirectories(dir);
        File file = dir.resolve(imeFajla).toFile();
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(file, podaci);
        return file.getAbsolutePath();
    }
}
