package tn.esprit.backend.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.dto.EntrepriseDto;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    IEntrepriseService service;

    @InjectMocks
    EntrepriseController controller;

    @Test
    void addIgnoresIdAndDelegatesToService() {
        when(service.addEntreprise(any(Entreprise.class))).thenAnswer(inv -> inv.getArgument(0));
        Entreprise result = controller.addEntreprise(new EntrepriseDto(7L, "A", "Tunis"));
        assertEquals("A", result.getNom());
        assertNull(result.getId());
    }

    @Test
    void updateKeepsIdAndDelegatesToService() {
        when(service.updateEntreprise(any(Entreprise.class))).thenAnswer(inv -> inv.getArgument(0));
        Entreprise result = controller.updateEntreprise(new EntrepriseDto(3L, "B", "Sfax"));
        assertEquals(3L, result.getId());
        assertEquals("Sfax", result.getAdresse());
    }

    @Test
    void deleteDelegatesToService() {
        controller.deleteEntreprise(5L);
        verify(service).deleteEntreprise(5L);
    }

    @Test
    void getByIdDelegatesToService() {
        Entreprise e = new Entreprise();
        when(service.getEntrepriseById(2L)).thenReturn(e);
        assertEquals(e, controller.getEntrepriseById(2L));
    }

    @Test
    void getAllDelegatesToService() {
        when(service.getAllEntreprises()).thenReturn(List.of(new Entreprise()));
        assertEquals(1, controller.getAllEntreprises().size());
    }
}
