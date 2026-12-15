
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private ProjetServiceImpl projetService;

    @Test
    void addProjetTest() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.addProjet(projet));
    }

    @Test
    void updateProjetTest() {
        Projet projet = new Projet();
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals(projet, projetService.updateProjet(projet));
    }

    @Test
    void deleteProjetTest() {
        projetService.deleteProjet(1L);
        verify(projetRepository).deleteById(1L);
    }

    @Test
    void getProjetByIdFoundTest() {
        Projet projet = new Projet();
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertEquals(projet, projetService.getProjetById(1L));
    }

    @Test
    void getProjetByIdNotFoundTest() {
        when(projetRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(projetService.getProjetById(1L));
    }

    @Test
    void getAllProjetsTest() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet()));

        assertEquals(1, projetService.getAllProjets().size());
    }
}
