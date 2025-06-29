package ar.edu.utn.dds.k3003.controller;

import ar.edu.utn.dds.k3003.facades.dtos.FuenteDTO;
import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class FuenteControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper;

    @Test
    public void fuentes_DeberiaRetornarListaVacia() throws Exception {
        mockMvc.perform(get("/api/fuentes"))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    public void agregarFuente_DeberiaRetornarFuenteCreada() throws Exception {
        FuenteDTO fuenteDTO = new FuenteDTO(null, "Fuente Test", "http://localhost:9999");

        mockMvc.perform(post("/api/fuentes")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(fuenteDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nombre").value("Fuente Test"))
                .andExpect(jsonPath("$.endpoint").value("http://localhost:9999"));
    }
}