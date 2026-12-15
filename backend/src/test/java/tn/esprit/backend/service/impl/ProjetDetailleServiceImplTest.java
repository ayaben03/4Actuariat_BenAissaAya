
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    private ProjetDetailleRepository projetDetailleRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetailleTest() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertEquals(detail, projetDetailleService.addProjetDetaille(detail));
    }

    @Test
    void updateProjetDetailleTest() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        assertEquals(detail, projetDetailleService.updateProjetDetaille(detail));
    }

    @Test
    void deleteProjetDetailleTest() {
        projetDetailleService.deleteProjetDetaille(1L);
        verify(projetDetailleRepository).deleteById(1L);
    }

    @Test
    void getProjetDetailleByIdFoundTest() {
        ProjetDetaille detail = new ProjetDetaille();
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));

        assertEquals(detail, projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getProjetDetailleByIdNotFoundTest() {
        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertNull(projetDetailleService.getProjetDetailleById(1L));
    }

    @Test
    void getAllProjetsDetaillesTest() {
        when(projetDetailleRepository.findAll())
                .thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, projetDetailleService.getAllProjetsDetailles().size());
    }

    @Test
    void getProjetDetaillesByProjetTest() {
        when(projetDetailleRepository.findByProjetId(1L))
                .thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(1L).size());
    }

    @Test
    void assignProjetDetailleToProjetTest() {
        ProjetDetaille detail = new ProjetDetaille();
        Projet projet = new Projet();

        when(projetDetailleRepository.findById(1L))
                .thenReturn(Optional.of(detail));
        when(projetRepository.findById(2L))
                .thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(detail)).thenReturn(detail);

        ProjetDetaille result =
                projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertSame(projet, result.getProjet());
        verify(projetDetailleRepository).save(detail);
    }
}
