package tn.esprit.backend.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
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
import tn.esprit.backend.repository.ProjetRepository;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository repository;

    @InjectMocks
    ProjetServiceImpl service;

    private Projet sample() {
        Projet p = new Projet();
        p.setId(1L);
        p.setSujet("DevOps");
        return p;
    }

    @Test
    void addProjetSavesAndReturns() {
        Projet p = sample();
        when(repository.save(p)).thenReturn(p);
        assertEquals("DevOps", service.addProjet(p).getSujet());
    }

    @Test
    void updateProjetSavesAndReturns() {
        Projet p = sample();
        when(repository.save(p)).thenReturn(p);
        assertEquals(1L, service.updateProjet(p).getId());
    }

    @Test
    void deleteProjetCallsRepository() {
        service.deleteProjet(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getByIdReturnsEntityWhenFound() {
        when(repository.findById(1L)).thenReturn(Optional.of(sample()));
        assertEquals("DevOps", service.getProjetById(1L).getSujet());
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getProjetById(9L));
    }

    @Test
    void getAllReturnsList() {
        when(repository.findAll()).thenReturn(List.of(sample()));
        assertEquals(1, service.getAllProjets().size());
    }
}
