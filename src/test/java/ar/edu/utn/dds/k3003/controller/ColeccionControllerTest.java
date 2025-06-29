package ar.edu.utn.dds.k3003.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
public class ColeccionControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void listarColecciones_DeberiaRetornarNotFoundSiNoHayHechos() throws Exception {
        mockMvc.perform(get("/api/colecciones"))
                .andExpect(status().isNotFound());
    }

}