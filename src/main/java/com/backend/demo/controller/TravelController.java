package com.backend.demo.controller;

import com.backend.demo.model.Travel;
import com.backend.demo.service.TravelService;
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
@RequestMapping("/api/travel")
public class TravelController {
    private final TravelService travelService;

    public TravelController(TravelService travelService) {
        this.travelService = travelService;
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping
    public ResponseEntity<List<Travel>> getAllTravel() {
        List<Travel> listTravel = travelService.getAllTravel();
        log.info("200 GET /api/travel");
        return ResponseEntity.ok(listTravel);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Travel> getTravelById(@PathVariable Long id) {
        Travel travel = travelService.getTravelById(id);
        log.info("200 GET /api/travel/{}", id);
        return ResponseEntity.ok(travel);
    }

    @GetMapping("/alamat/{alamat}")
    public ResponseEntity<List<Travel>> getAllTravelByAlamat(@PathVariable String alamat) {
        if (alamat.isBlank()) {
            alamat = "Jakarta";
        }
        List<Travel> listTravel = travelService.getAllTravelByAlamat(alamat);
        log.info("200 GET /api/travel/alamat/{}", alamat);
        return ResponseEntity.ok(listTravel);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Created"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
    })
    @PostMapping
    public ResponseEntity<Travel> createTravel(@Valid @RequestBody Travel travel) { // Do not include idTravel in the payload
        Travel createdTravel = travelService.createTravel(travel);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}").buildAndExpand(createdTravel.getId()).toUri();

        log.info("200 POST /api/travel");
        return ResponseEntity.created(location).build();
    }

    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Success"),
            @ApiResponse(responseCode = "400", description = "Validation failed"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Travel> updateTravel(@PathVariable Long id, @Valid @RequestBody Travel travel) {
        Travel updatedTravel = travelService.updateTravel(id, travel);
        log.info("200 PUT /api/travel/{}", id);
        return ResponseEntity.ok(updatedTravel);
    }

    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "No Content"),
            @ApiResponse(responseCode = "404", description = "Not Found")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Object> deleteTravel(@PathVariable Long id) {
        travelService.deleteTravel(id);
        log.info("204 DELETE /api/travel/{}", id);
        return ResponseEntity.noContent().build();
    }
}