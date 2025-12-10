package com.backend.demo.controller;

import com.backend.demo.model.Tiket;
import com.backend.demo.service.TiketService;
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
@RequestMapping("/api/tiket")
public class TiketController {
    private final TiketService tiketService;

    public TiketController(TiketService tiketService) {
        this.tiketService = tiketService;
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping
    public ResponseEntity<List<Tiket>> getAllTiket() {
        List<Tiket> listTiket = tiketService.getAllTiket();
        log.info("200 GET /api/tiket");
        return ResponseEntity.ok(listTiket);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Tiket> getTiketById(@PathVariable Long id) {
        Tiket tiket = tiketService.getTiketById(id);
        log.info("200 GET /api/tiket/{}", id);
        return ResponseEntity.ok(tiket);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Created"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @PostMapping
    public ResponseEntity<Tiket> createTiket(@Valid @RequestBody Tiket tiket) { // Do not include idTiket in the payload
        Tiket createdTiket = tiketService.createTiket(tiket);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(createdTiket.getId()).toUri();

        log.info("200 POST /api/tiket");
        return ResponseEntity.created(location).build();
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Tiket> updateTiket(@PathVariable Long id, @Valid @RequestBody Tiket tiket) {
        Tiket updatedTiket = tiketService.updateTiket(id, tiket);
        log.info("200 PUT /api/tiket/{}", id);
        return ResponseEntity.ok(updatedTiket);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "No Content"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTiket(@PathVariable Long id) {
        tiketService.deleteTiket(id);
        log.info("204 DELETE /api/tiket/{}", id);
        return ResponseEntity.noContent().build();
    }
}