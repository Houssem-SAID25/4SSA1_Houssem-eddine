package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl service;

    private Equipe sample() {
        Equipe e = new Equipe();
        e.setId(1L);
        e.setNom("Alpha");
        e.setSpecialite("Dev");
        return e;
    }

    @Test
    void addEquipeSavesAndReturns() {
        Equipe e = sample();
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals("Alpha", service.addEquipe(e).getNom());
    }

    @Test
    void updateEquipeSavesAndReturns() {
        Equipe e = sample();
        when(equipeRepository.save(e)).thenReturn(e);
        assertEquals(1L, service.updateEquipe(e).getId());
    }

    @Test
    void deleteEquipeCallsRepository() {
        service.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getByIdReturnsEntityWhenFound() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));
        assertEquals("Dev", service.getEquipeById(1L).getSpecialite());
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(equipeRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEquipeById(9L));
    }

    @Test
    void getAllReturnsList() {
        when(equipeRepository.findAll()).thenReturn(List.of(sample()));
        assertEquals(1, service.getAllEquipes().size());
    }

    @Test
    void getByEntrepriseReturnsList() {
        when(equipeRepository.findByEntrepriseId(4L)).thenReturn(List.of(sample()));
        assertEquals(1, service.getEquipesByEntreprise(4L).size());
    }

    @Test
    void assignEquipeToEntrepriseSetsEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(4L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));
        when(entrepriseRepository.findById(4L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));
        assertSame(entreprise, service.assignEquipeToEntreprise(1L, 4L).getEntreprise());
    }

    @Test
    void assignEquipeToProjetAddsProjet() {
        Projet projet = new Projet();
        projet.setId(6L);
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(sample()));
        when(projetRepository.findById(6L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(any(Equipe.class))).thenAnswer(inv -> inv.getArgument(0));
        assertEquals(1, service.assignEquipeToProjet(1L, 6L).getProjets().size());
    }
}
