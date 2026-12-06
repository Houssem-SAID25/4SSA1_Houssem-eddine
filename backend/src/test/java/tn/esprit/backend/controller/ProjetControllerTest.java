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

import tn.esprit.backend.dto.ProjetDto;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    IProjetService service;

    @InjectMocks
    ProjetController controller;

    @Test
    void addIgnoresId() {
        when(service.addProjet(any(Projet.class))).thenAnswer(inv -> inv.getArgument(0));
        Projet result = controller.addProjet(new ProjetDto(9L, "DevOps"));
        assertNull(result.getId());
        assertEquals("DevOps", result.getSujet());
    }

    @Test
    void updateKeepsId() {
        when(service.updateProjet(any(Projet.class))).thenAnswer(inv -> inv.getArgument(0));
        assertEquals(3L, controller.updateProjet(new ProjetDto(3L, "Cloud")).getId());
    }

    @Test
    void deleteDelegates() {
        controller.deleteProjet(5L);
        verify(service).deleteProjet(5L);
    }

    @Test
    void getByIdDelegates() {
        Projet p = new Projet();
        when(service.getProjetById(2L)).thenReturn(p);
        assertEquals(p, controller.getProjetById(2L));
    }

    @Test
    void getAllDelegates() {
        when(service.getAllProjets()).thenReturn(List.of(new Projet()));
        assertEquals(1, controller.getAllProjets().size());
    }
}
