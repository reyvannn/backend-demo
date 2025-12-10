package com.backend.demo.controller;

import com.backend.demo.model.Travel;
import com.backend.demo.service.TravelService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.eq;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(TravelController.class)
class TravelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TravelService travelService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllTravel() throws Exception {
        Mockito.when(travelService.getAllTravel()).thenReturn(List.of(new Travel()));
        mockMvc.perform(get("/api/travel"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void getTravelById() throws Exception {
        Travel t = new Travel();
        t.setId(1L);
        Mockito.when(travelService.getTravelById(1L)).thenReturn(t);

        mockMvc.perform(get("/api/travel/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void getAllTravelByAlamat_Valid() throws Exception {
        Mockito.when(travelService.getAllTravelByAlamat("Bandung")).thenReturn(List.of(new Travel()));
        mockMvc.perform(get("/api/travel/alamat/Bandung"))
                .andExpect(status().isOk());
    }

    @Test
    void getAllTravelByAlamat_Blank() throws Exception {
        // The controller logic converts blank string to "Jakarta"
        Mockito.when(travelService.getAllTravelByAlamat("Jakarta")).thenReturn(List.of(new Travel()));

        // Pass a space to trigger .isBlank()
        mockMvc.perform(get("/api/travel/alamat/ "))
                .andExpect(status().isOk());

        Mockito.verify(travelService).getAllTravelByAlamat("Jakarta");
    }

    @Test
    void createTravel() throws Exception {
        Travel req = new Travel();
        req.setNamaTravel("Bus A");
        req.setNomorTelepon("123");
        req.setNomorPolisi("B 123");

        Travel created = new Travel();
        created.setId(5L);

        Mockito.when(travelService.createTravel(Mockito.any(Travel.class))).thenReturn(created);

        mockMvc.perform(post("/api/travel")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    void updateTravel() throws Exception {
        Travel req = new Travel();
        req.setNamaTravel("Bus A");
        req.setNomorTelepon("123");
        req.setNomorPolisi("B 123");

        Travel updated = new Travel();
        updated.setId(1L);
        updated.setNamaTravel("Bus A");

        Mockito.when(travelService.updateTravel(eq(1L), Mockito.any(Travel.class))).thenReturn(updated);

        mockMvc.perform(put("/api/travel/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteTravel() throws Exception {
        Mockito.doNothing().when(travelService).deleteTravel(1L);
        mockMvc.perform(delete("/api/travel/1"))
                .andExpect(status().isNoContent());
    }
}