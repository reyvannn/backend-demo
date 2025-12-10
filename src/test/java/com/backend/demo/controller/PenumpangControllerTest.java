package com.backend.demo.controller;

import com.backend.demo.model.Penumpang;
import com.backend.demo.service.PenumpangService;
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

@WebMvcTest(PenumpangController.class)
class PenumpangControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private PenumpangService penumpangService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void getAllPenumpang() throws Exception {
        Mockito.when(penumpangService.getAllPenumpang()).thenReturn(List.of(new Penumpang(1L, "Test", "123")));

        mockMvc.perform(get("/api/penumpang"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.size()").value(1));
    }

    @Test
    void getPenumpangById() throws Exception {
        Mockito.when(penumpangService.getPenumpangById(1L)).thenReturn(new Penumpang(1L, "Test", "123"));

        mockMvc.perform(get("/api/penumpang/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.idPenumpang").value(1));
    }

    @Test
    void createPenumpang() throws Exception {
        Penumpang req = new Penumpang(null, "Name", "12345");
        Penumpang created = new Penumpang(10L, "Name", "12345");

        Mockito.when(penumpangService.createPenumpang(Mockito.any(Penumpang.class))).thenReturn(created);

        mockMvc.perform(post("/api/penumpang")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"));
    }

    @Test
    void updatePenumpang() throws Exception {
        Penumpang req = new Penumpang(null, "Updated", "12345");
        Penumpang updated = new Penumpang(1L, "Updated", "12345");

        Mockito.when(penumpangService.updatePenumpang(eq(1L), Mockito.any(Penumpang.class))).thenReturn(updated);

        mockMvc.perform(put("/api/penumpang/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(req)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nama").value("Updated"));
    }

    @Test
    void deletePenumpang() throws Exception {
        Mockito.doNothing().when(penumpangService).deletePenumpang(1L);

        mockMvc.perform(delete("/api/penumpang/1"))
                .andExpect(status().isNoContent());
    }
}