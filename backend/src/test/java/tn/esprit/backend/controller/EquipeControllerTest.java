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
import tn.esprit.backend.dto.EquipeDto;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    IEquipeService service;

    @InjectMocks
    EquipeController controller;

    @Test
    void addIgnoresIdAndKeepsEntreprise() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));
        Equipe result = controller.addEquipe(new EquipeDto(9L, "Alpha", "Dev", new EntrepriseDto(2L, "E", "Tunis")));
        assertNull(result.getId());
        assertEquals(2L, result.getEntreprise().getId());
    }

    @Test
    void addWithoutEntrepriseWorks() {
        when(service.addEquipe(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));
        Equipe result = controller.addEquipe(new EquipeDto(null, "B", "Ops", null));
        assertNull(result.getEntreprise());
        assertEquals("Ops", result.getSpecialite());
    }

    @Test
    void updateKeepsId() {
        when(service.updateEquipe(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));
        assertEquals(3L, controller.updateEquipe(new EquipeDto(3L, "C", "QA", null)).getId());
    }

    @Test
    void deleteDelegates() {
        controller.deleteEquipe(5L);
        verify(service).deleteEquipe(5L);
    }

    @Test
    void getByIdDelegates() {
        Equipe e = new Equipe();
        when(service.getEquipeById(2L)).thenReturn(e);
        assertEquals(e, controller.getEquipeById(2L));
    }

    @Test
    void getAllDelegates() {
        when(service.getAllEquipes()).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getAllEquipes().size());
    }

    @Test
    void byEntrepriseDelegates() {
        when(service.getEquipesByEntreprise(4L)).thenReturn(List.of(new Equipe()));
        assertEquals(1, controller.getEquipesByEntreprise(4L).size());
    }

    @Test
    void assignEntrepriseDelegates() {
        Equipe e = new Equipe();
        when(service.assignEquipeToEntreprise(1L, 4L)).thenReturn(e);
        assertEquals(e, controller.assignEquipeToEntreprise(1L, 4L));
    }

    @Test
    void assignProjetDelegates() {
        Equipe e = new Equipe();
        when(service.assignEquipeToProjet(1L, 6L)).thenReturn(e);
        assertEquals(e, controller.assignEquipeToProjet(1L, 6L));
    }
}
