
package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.*;
import tn.esprit.backend.repository.*;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;

    @Mock
    private EntrepriseRepository entrepriseRepository;

    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    @Test
    void addEquipeTest() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.addEquipe(equipe));
    }

    @Test
    void updateEquipeTest() {
        Equipe equipe = new Equipe();
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        assertEquals(equipe, equipeService.updateEquipe(equipe));
    }

    @Test
    void deleteEquipeTest() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void getEquipeByIdFoundTest() {
        Equipe equipe = new Equipe();
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));

        assertEquals(equipe, equipeService.getEquipeById(1L));
    }

    @Test
    void getEquipeByIdNotFoundTest() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(1L));
    }

    @Test
    void getAllEquipesTest() {
        when(equipeRepository.findAll()).thenReturn(List.of(new Equipe()));

        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void getEquipesByEntrepriseTest() {
        when(equipeRepository.findByEntrepriseId(1L))
                .thenReturn(List.of(new Equipe()));

        assertEquals(1, equipeService.getEquipesByEntreprise(1L).size());
    }

    @Test
    void assignEquipeToEntrepriseTest() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertSame(entreprise, result.getEntreprise());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void assignEquipeToProjetTest() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());
        Projet projet = new Projet();

        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 2L);

        assertTrue(result.getProjets().contains(projet));
        verify(equipeRepository).save(equipe);
    }
}
