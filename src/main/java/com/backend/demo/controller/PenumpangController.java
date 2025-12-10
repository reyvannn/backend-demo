package com.backend.demo.controller;

import com.backend.demo.model.Penumpang;
import com.backend.demo.service.PenumpangService;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/penumpang")
public class PenumpangController {
    private final PenumpangService penumpangService;

    public PenumpangController(PenumpangService penumpangService) {
        this.penumpangService = penumpangService;
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping
    public ResponseEntity<List<Penumpang>> getAllPenumpang() {
        List<Penumpang> listPenumpang = penumpangService.getAllPenumpang();
        log.info("200 GET /api/penumpang");
        return ResponseEntity.ok(listPenumpang);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Penumpang> getPenumpangById(@PathVariable Long id) {
        Penumpang penumpang = penumpangService.getPenumpangById(id);
        log.info("200 GET /api/penumpang/{}", id);
        return ResponseEntity.ok(penumpang);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Created"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
    })
    @PostMapping
    public ResponseEntity<Penumpang> createPenumpang(@Valid @RequestBody Penumpang penumpang) { // Do not include idPenumpang in the payload
        Penumpang createdPenumpang = penumpangService.createPenumpang(penumpang);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(createdPenumpang.getIdPenumpang()).toUri();

        log.info("200 POST /api/penumpang");
        return ResponseEntity.created(location).build();
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Penumpang> updatePenumpang(@PathVariable Long id, @Valid @RequestBody Penumpang penumpang) {
        Penumpang updatedPenumpang = penumpangService.updatePenumpang(id, penumpang);
        log.info("200 PUT /api/penumpang/{}", id);
        return ResponseEntity.ok(updatedPenumpang);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "No Content"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deletePenumpang(@PathVariable Long id) {
        penumpangService.deletePenumpang(id);
        log.info("204 DELETE /api/penumpang/{}", id);
        return ResponseEntity.noContent().build();
    }
}