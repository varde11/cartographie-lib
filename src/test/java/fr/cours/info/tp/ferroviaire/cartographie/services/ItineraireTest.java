package fr.cours.info.tp.ferroviaire.cartographie.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Itineraire;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ItineraireTest {
    private final CartographieService service = new CartographieServiceImpl();

    @BeforeEach
    void preparer() {
        for (String nom : List.of("A", "B", "C", "Isolee")) {
            service.creerGare(nom, 1);
        }
    }

    private CheminDeFer relier(String id, double distance, String... gares) {
        CheminDeFer chemin = service.creerCheminDeFer(id, distance);
        service.ajouterVoie(id, 1, 160);
        for (String gare : gares) {
            service.associerGare(id, gare);
        }
        return chemin;
    }

    @Test
    void calculer_distance_ok() {
        CheminDeFer ab = relier("AB", 80, "A", "B");
        CheminDeFer bc = relier("BC", 120, "B", "C");

        assertEquals(0, service.calculerDistance(List.of()));
        assertEquals(80, service.calculerDistance(List.of(ab)));
        assertEquals(200, service.calculerDistance(List.of(ab, bc)));
        assertEquals(200, service.calculerDistance(List.of(bc, ab)));
    }

    @Test
    void calculer_distance_chemins_non_consecutifs_refuse() {
        CheminDeFer ab = relier("AB", 80, "A", "B");
        CheminDeFer bc = relier("BC", 120, "B", "C");
        CheminDeFer bIsolee = relier("BI", 10, "B", "Isolee");
        CheminDeFer libre = relier("L", 5);

        assertThrows(CartographieException.class, () -> service.calculerDistance(List.of(ab, libre)));
        // BC mène en C : on ne peut pas repartir de B.
        assertThrows(CartographieException.class, () -> service.calculerDistance(List.of(ab, bc, bIsolee)));
    }

    @Test
    void itineraire_le_plus_court_dans_les_deux_sens() {
        CheminDeFer ab = relier("AB", 80, "A", "B");
        CheminDeFer bc = relier("BC", 120, "B", "C");
        relier("AC", 300, "A", "C");

        Itineraire aller = service.rechercherItineraire("A", "C").orElseThrow();
        assertEquals(List.of(ab, bc), aller.chemins());
        assertEquals(200, aller.distanceKm());
        assertEquals("A", aller.depart().getNom());

        assertEquals(List.of(bc, ab), service.rechercherItineraire("C", "A").orElseThrow().chemins());
    }

    @Test
    void itineraire_par_une_jonction() {
        CheminDeFer debut = relier("AJ", 30, "A");
        CheminDeFer fin = relier("JB", 40, "B");
        service.associerChemins("AJ", "JB");

        Itineraire itineraire = service.rechercherItineraire("A", "B").orElseThrow();
        assertEquals(List.of(debut, fin), itineraire.chemins());
        assertEquals(70, itineraire.distanceKm());
        assertEquals(70, service.calculerDistance(itineraire.chemins()));
    }

    @Test
    void itineraire_impossible() {
        relier("AB", 80, "A", "B");
        service.creerCheminDeFer("SansVoie", 10);
        service.associerGare("SansVoie", "B");
        service.associerGare("SansVoie", "C");

        assertTrue(service.rechercherItineraire("A", "Isolee").isEmpty());
        assertTrue(service.rechercherItineraire("A", "C").isEmpty());
    }

    @Test
    void itineraire_refuse() {
        assertThrows(CartographieException.class, () -> service.rechercherItineraire("A", "A"));
        assertThrows(CartographieException.class, () -> service.rechercherItineraire("A", "X"));
    }
}
