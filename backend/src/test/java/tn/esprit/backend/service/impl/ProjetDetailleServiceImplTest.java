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

import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl service;

    private ProjetDetaille sample() {
        ProjetDetaille p = new ProjetDetaille();
        p.setId(1L);
        p.setDescription("Pipeline CI/CD");
        p.setTechnologie("Jenkins");
        return p;
    }

    @Test
    void addSavesAndReturns() {
        ProjetDetaille p = sample();
        when(projetDetailleRepository.save(p)).thenReturn(p);
        assertEquals("Jenkins", service.addProjetDetaille(p).getTechnologie());
    }

    @Test
    void updateSavesAndReturns() {
        ProjetDetaille p = sample();
        when(projetDetailleRepository.save(p)).thenReturn(p);
        assertEquals(1L, service.updateProjetDetaille(p).getId());
    }

    @Test
    void deleteCallsRepository() {
        service.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getByIdReturnsEntityWhenFound() {
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(sample()));
        assertEquals("Pipeline CI/CD", service.getProjetDetailleById(1L).getDescription());
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(projetDetailleRepository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetDetailleById(9L));
    }

    @Test
    void getAllReturnsList() {
        when(projetDetailleRepository.findAll()).thenReturn(List.of(sample()));
        assertEquals(1, service.getAllProjetsDetailles().size());
    }

    @Test
    void getByProjetReturnsList() {
        when(projetDetailleRepository.findByProjetId(3L)).thenReturn(List.of(sample()));
        assertEquals(1, service.getProjetDetaillesByProjet(3L).size());
    }

    @Test
    void assignSetsProjet() {
        Projet projet = new Projet();
        projet.setId(3L);
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(sample()));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(any(ProjetDetaille.class))).thenAnswer(inv -> inv.getArgument(0));
        assertSame(projet, service.assignProjetDetailleToProjet(1L, 3L).getProjet());
    }
}
