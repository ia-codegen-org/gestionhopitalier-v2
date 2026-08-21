package com.gestionhopitalier.rendezvous;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Test unitaire du Controller généré automatiquement par IACodeGen.
 */
@WebMvcTest(RendezVousController.class)
@AutoConfigureMockMvc(addFilters = false)
class RendezVousControllerTest {

    @Autowired
    private MockMvc mockMvc;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @MockitoBean
    private RendezVousService service;

    @MockitoBean
    private com.gestionhopitalier.security.SecurityUtils securityUtils;

    @MockitoBean
    private com.gestionhopitalier.security.JwtUtil jwtUtil;

    @MockitoBean
    private com.gestionhopitalier.security.UserDetailsServiceImpl userDetailsService;

    @Test
    @WithMockUser(roles = "ADMIN")
    void getAll_retourneLaListe() throws Exception {
        RendezVousResponseDTO dto = new RendezVousResponseDTO();
        dto.setId(1L);

        when(service.findAll()).thenReturn(List.of(dto));

        mockMvc.perform(get("/api/rendezvous"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$[0].id").value(1L));

        verify(service).findAll();
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void getById_quandEntiteExiste_retourne200() throws Exception {
        RendezVousResponseDTO dto = new RendezVousResponseDTO();
        dto.setId(1L);

        when(service.findById(1L)).thenReturn(dto);

        mockMvc.perform(get("/api/rendezvous/1"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void getById_quandEntiteAbsente_retourne404() throws Exception {
        when(service.findById(999L))
            .thenThrow(new com.gestionhopitalier.exception.ResourceNotFoundException(
                "RendezVous not found"));

        mockMvc.perform(get("/api/rendezvous/999"))
            .andExpect(status().isNotFound());
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void create_avecDonneesValides_retourne200() throws Exception {
        RendezVousCreateDTO createDto = new RendezVousCreateDTO();
        createDto.setDate(new java.util.Date(System.currentTimeMillis() + 86400000L));
        createDto.setHeure("test");
        RendezVousResponseDTO responseDto = new RendezVousResponseDTO();
        responseDto.setId(1L);

        when(service.create(any(RendezVousCreateDTO.class)))
            .thenReturn(responseDto);

        mockMvc.perform(post("/api/rendezvous")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(createDto)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.id").value(1L));
    }

    @Test
    @WithMockUser(roles = "ADMIN")
    void delete_quandEntiteExiste_retourne204() throws Exception {
        doNothing().when(service).delete(1L);

        mockMvc.perform(delete("/api/rendezvous/1"))
            .andExpect(status().isNoContent());

        verify(service).delete(1L);
    }

}
