package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.ProjetDetailleDto;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    IProjetDetailleService service;

    @InjectMocks
    ProjetDetailleController controller;

    private ProjetDetailleDto dto(Long id) {
        return new ProjetDetailleDto(id, "Pipeline", "Jenkins", 1500.0, LocalDate.of(2026, 1, 15));
    }

    @Test
    void addIgnoresIdAndKeepsFields() {
        when(service.addProjetDetaille(any(ProjetDetaille.class))).thenAnswer(inv -> inv.getArgument(0));
        ProjetDetaille result = controller.addProjetDetaille(dto(9L));
        assertNull(result.getId());
        assertEquals(1500.0, result.getCoutProvisoire());
        assertEquals(LocalDate.of(2026, 1, 15), result.getDateDebut());
    }

    @Test
    void updateKeepsId() {
        when(service.updateProjetDetaille(any(ProjetDetaille.class))).thenAnswer(inv -> inv.getArgument(0));
        assertEquals(3L, controller.updateProjetDetaille(dto(3L)).getId());
    }

    @Test
    void deleteDelegates() {
        controller.deleteProjetDetaille(5L);
        verify(service).deleteProjetDetaille(5L);
    }

    @Test
    void getByIdDelegates() {
        ProjetDetaille p = new ProjetDetaille();
        when(service.getProjetDetailleById(2L)).thenReturn(p);
        assertEquals(p, controller.getProjetDetailleById(2L));
    }

    @Test
    void getAllDelegates() {
        when(service.getAllProjetsDetailles()).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getAllProjetsDetailles().size());
    }

    @Test
    void byProjetDelegates() {
        when(service.getProjetDetaillesByProjet(4L)).thenReturn(List.of(new ProjetDetaille()));
        assertEquals(1, controller.getProjetDetaillesByProjet(4L).size());
    }

    @Test
    void assignProjetDelegates() {
        ProjetDetaille p = new ProjetDetaille();
        when(service.assignProjetDetailleToProjet(1L, 4L)).thenReturn(p);
        assertEquals(p, controller.assignProjetDetailleToProjet(1L, 4L));
    }
}
