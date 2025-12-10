package com.backend.demo.controller;

import com.backend.demo.model.Tiket;
import com.backend.demo.service.TiketService;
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

@WebMvcTest(TiketController.class)
class TiketControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TiketService tiketService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllTiket() throws Exception {
        Mockito.when(tiketService.getAllTiket()).thenReturn(List.of(new Tiket()));
        mockMvc.perform(get("/api/tiket"))
                .andExpect(status().isOk());
    }

    @Test
    void getTiketById() throws Exception {
        Tiket t = new Tiket();
        t.setId(1L);
        Mockito.when(tiketService.getTiketById(1L)).thenReturn(t);
        mockMvc.perform(get("/api/tiket/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1));
    }

    @Test
    void createTiket() throws Exception {
        Tiket req = new Tiket();
        req.setIdPenumpang(1L);
        req.setIdTravel(2L);

        Tiket created = new Tiket();
        created.setId(99L);

        Mockito.when(tiketService.createTiket(Mockito.any(Tiket.class))).thenReturn(created);

        mockMvc.perform(post("/api/tiket")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    void updateTiket() throws Exception {
        Tiket req = new Tiket();
        req.setIdPenumpang(1L);
        req.setIdTravel(2L);

        Tiket updated = new Tiket();
        updated.setId(1L);

        Mockito.when(tiketService.updateTiket(eq(1L), Mockito.any(Tiket.class))).thenReturn(updated);

        mockMvc.perform(put("/api/tiket/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk());
    }

    @Test
    void deleteTiket() throws Exception {
        Mockito.doNothing().when(tiketService).deleteTiket(1L);
        mockMvc.perform(delete("/api/tiket/1"))
                .andExpect(status().isNoContent());
    }
}