package fr.cours.info.tp.ferroviaire.cartographie.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

class GestionGaresTest {
    private final CartographieService service = new CartographieServiceImpl();

    @Test
    void creer_gare_ok() {
        Gare gare = service.creerGare("Le Mans", 4);

        assertEquals("Le Mans", gare.getNom());
        assertEquals(4, gare.getNombreQuais());
        assertSame(gare, service.rechercherGare("Le Mans").orElseThrow());
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "  "})
    void creer_gare_sans_nom_refuse(String nom) {
        assertThrows(CartographieException.class, () -> service.creerGare(nom, 1));
    }

    @Test
    void creer_gare_sans_quai_refuse() {
        assertThrows(CartographieException.class, () -> service.creerGare("Le Mans", 0));
    }

    @Test
    void creer_gare_en_double_refuse() {
        service.creerGare("Le Mans", 1);

        assertThrows(CartographieException.class, () -> service.creerGare("Le Mans", 2));
        assertEquals(1, service.listerGares().size());
    }

    @Test
    void modifier_gare_ok() {
        Gare gare = service.creerGare("Le Mans", 1);

        assertSame(gare, service.modifierGare("Le Mans", "Le Mans Nord", 3));
        assertEquals(3, gare.getNombreQuais());
        assertTrue(service.rechercherGare("Le Mans").isEmpty());
        assertTrue(service.rechercherGare("Le Mans Nord").isPresent());
    }

    @Test
    void modifier_seulement_les_quais_ok() {
        service.creerGare("Le Mans", 1);

        assertEquals(2, service.modifierGare("Le Mans", "Le Mans", 2).getNombreQuais());
    }

    @Test
    void modifier_vers_un_nom_pris_refuse() {
        service.creerGare("Le Mans", 1);
        service.creerGare("Laval", 1);

        assertThrows(CartographieException.class, () -> service.modifierGare("Laval", "Le Mans", 1));
        assertTrue(service.rechercherGare("Laval").isPresent());
    }

    @Test
    void modifier_ou_supprimer_gare_inconnue_refuse() {
        assertThrows(CartographieException.class, () -> service.modifierGare("X", "Y", 1));
        assertThrows(CartographieException.class, () -> service.supprimerGare("X"));
    }

    @Test
    void supprimer_gare_ok() {
        service.creerGare("Le Mans", 1);
        service.supprimerGare("Le Mans");

        assertEquals(List.of(), service.listerGares());
    }
}
