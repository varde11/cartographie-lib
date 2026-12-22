package fr.cours.info.tp.ferroviaire.cartographie.services;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import fr.cours.info.tp.ferroviaire.cartographie.models.Jonction;
import fr.cours.info.tp.ferroviaire.cartographie.models.Voie;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class GestionCheminsDeFerTest {
    private final CartographieService service = new CartographieServiceImpl();
    private Gare gareA;
    private Gare gareB;
    private CheminDeFer chemin1;
    private CheminDeFer chemin2;

    @BeforeEach
    void preparer() {
        gareA = service.creerGare("A", 1);
        gareB = service.creerGare("B", 1);
        chemin1 = service.creerCheminDeFer("C1", 10);
        chemin2 = service.creerCheminDeFer("C2", 20);
    }

    @Test
    void creer_et_modifier_chemin_ok() {
        assertEquals(List.of(chemin1, chemin2), service.listerCheminsDeFer());
        assertSame(chemin1, service.modifierCheminDeFer("C1", 12.5));
        assertEquals(12.5, chemin1.getDistanceKm());
    }

    @ParameterizedTest
    @ValueSource(doubles = {0, -1, Double.NaN, Double.POSITIVE_INFINITY})
    void distance_invalide_refuse(double distance) {
        assertThrows(CartographieException.class, () -> service.creerCheminDeFer("C3", distance));
        assertThrows(CartographieException.class, () -> service.modifierCheminDeFer("C1", distance));
        assertEquals(10, chemin1.getDistanceKm());
    }

    @Test
    void identifiant_vide_ou_en_double_refuse() {
        assertThrows(CartographieException.class, () -> service.creerCheminDeFer(" ", 1));
        assertThrows(CartographieException.class, () -> service.creerCheminDeFer("C1", 1));
    }

    @Test
    void chemin_inconnu_refuse() {
        assertThrows(CartographieException.class, () -> service.modifierCheminDeFer("X", 1));
        assertThrows(CartographieException.class, () -> service.supprimerCheminDeFer("X"));
        assertThrows(CartographieException.class, () -> service.ajouterVoie("X", 1, 100));
        assertThrows(CartographieException.class, () -> service.associerGare("X", "A"));
    }

    @Test
    void ajouter_voie_ok() {
        Voie voie = service.ajouterVoie("C1", 1, 160);

        assertEquals(1, voie.getNumero());
        assertEquals(160, voie.getVitesseMaxKmh());
        assertSame(chemin1, voie.getCheminDeFer());
        assertEquals(List.of(voie), chemin1.getVoies());
    }

    @Test
    void voie_en_double_ou_sans_vitesse_refuse() {
        service.ajouterVoie("C1", 1, 160);

        assertThrows(CartographieException.class, () -> service.ajouterVoie("C1", 1, 100));
        assertThrows(CartographieException.class, () -> service.ajouterVoie("C1", 2, 0));
        assertDoesNotThrow(() -> service.ajouterVoie("C2", 1, 100));
    }

    @Test
    void supprimer_voie_ok() {
        service.ajouterVoie("C1", 1, 160);
        service.supprimerVoie("C1", 1);

        assertTrue(chemin1.getVoies().isEmpty());
        assertThrows(CartographieException.class, () -> service.supprimerVoie("C1", 1));
    }

    @Test
    void associer_deux_gares_ok() {
        service.associerGare("C1", "A");
        service.associerGare("C1", "B");

        assertEquals(List.of(gareA, gareB), chemin1.getExtremites());
    }

    @Test
    void associer_gare_refuse() {
        service.associerGare("C1", "A");
        assertThrows(CartographieException.class, () -> service.associerGare("C1", "A"));
        assertThrows(CartographieException.class, () -> service.associerGare("C1", "X"));

        service.associerGare("C1", "B");
        service.creerGare("D", 1);
        assertThrows(CartographieException.class, () -> service.associerGare("C1", "D"));
    }

    @Test
    void supprimer_gare_reliee_refuse() {
        service.associerGare("C1", "A");
        assertThrows(CartographieException.class, () -> service.supprimerGare("A"));

        service.supprimerCheminDeFer("C1");
        assertDoesNotThrow(() -> service.supprimerGare("A"));
    }

    @Test
    void associer_chemins_ok() {
        Jonction jonction = service.associerChemins("C1", "C2");

        assertEquals(List.of(jonction), chemin1.getExtremites());
        assertEquals(List.of(jonction), chemin2.getExtremites());
    }

    @Test
    void associer_chemins_refuse() {
        assertThrows(CartographieException.class, () -> service.associerChemins("C1", "C1"));

        service.associerGare("C2", "A");
        service.associerGare("C2", "B");
        assertThrows(CartographieException.class, () -> service.associerChemins("C1", "C2"));
        assertTrue(chemin1.getExtremites().isEmpty());
    }

    @Test
    void supprimer_chemin_libere_la_jonction() {
        service.associerChemins("C1", "C2");
        service.supprimerCheminDeFer("C1");

        assertEquals(List.of(chemin2), service.listerCheminsDeFer());
        assertTrue(chemin2.getExtremites().isEmpty());
    }

    @Test
    void creer_aiguillage_ok() {
        Voie voie1 = service.ajouterVoie("C1", 1, 160);
        Voie voie2 = service.ajouterVoie("C1", 2, 160);
        Voie voie3 = service.ajouterVoie("C2", 1, 160);
        service.associerChemins("C1", "C2");

        assertSame(voie1, service.creerAiguillage(voie1, voie2).origine());
        assertSame(voie3, service.creerAiguillage(voie1, voie3).destination());
        assertDoesNotThrow(() -> service.creerAiguillage(voie2, voie1));
    }

    @Test
    void creer_aiguillage_refuse() {
        Voie voie1 = service.ajouterVoie("C1", 1, 160);
        Voie voie2 = service.ajouterVoie("C1", 2, 160);
        Voie isolee = service.ajouterVoie("C2", 1, 160);

        assertThrows(CartographieException.class, () -> service.creerAiguillage(voie1, voie1));
        assertThrows(CartographieException.class, () -> service.creerAiguillage(voie1, isolee));
        assertThrows(CartographieException.class, () -> service.creerAiguillage(voie1, null));

        service.creerAiguillage(voie1, voie2);
        assertThrows(CartographieException.class, () -> service.creerAiguillage(voie1, voie2));
        service.supprimerVoie("C1", 2);
        assertThrows(CartographieException.class, () -> service.creerAiguillage(voie1, voie2));
    }
}
