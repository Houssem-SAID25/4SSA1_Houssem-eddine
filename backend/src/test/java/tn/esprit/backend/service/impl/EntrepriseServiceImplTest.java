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

import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository repository;

    @InjectMocks
    EntrepriseServiceImpl service;

    private Entreprise sample() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        e.setNom("Esprit");
        e.setAdresse("Tunis");
        return e;
    }

    @Test
    void addEntrepriseSavesAndReturns() {
        Entreprise e = sample();
        when(repository.save(e)).thenReturn(e);
        assertEquals("Esprit", service.addEntreprise(e).getNom());
        verify(repository).save(e);
    }

    @Test
    void updateEntrepriseSavesAndReturns() {
        Entreprise e = sample();
        when(repository.save(e)).thenReturn(e);
        assertEquals(1L, service.updateEntreprise(e).getId());
    }

    @Test
    void deleteEntrepriseCallsRepository() {
        service.deleteEntreprise(1L);
        verify(repository).deleteById(1L);
    }

    @Test
    void getByIdReturnsEntityWhenFound() {
        Entreprise e = sample();
        when(repository.findById(1L)).thenReturn(Optional.of(e));
        assertEquals("Tunis", service.getEntrepriseById(1L).getAdresse());
    }

    @Test
    void getByIdReturnsNullWhenMissing() {
        when(repository.findById(9L)).thenReturn(Optional.empty());
        assertNull(service.getEntrepriseById(9L));
    }

    @Test
    void getAllReturnsList() {
        when(repository.findAll()).thenReturn(List.of(sample()));
        assertEquals(1, service.getAllEntreprises().size());
    }
}
