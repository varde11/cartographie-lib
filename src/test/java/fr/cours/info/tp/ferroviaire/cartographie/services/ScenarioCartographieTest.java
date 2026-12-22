package fr.cours.info.tp.ferroviaire.cartographie.services;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import java.util.List;
import org.junit.jupiter.api.Test;

/** Scénario 1 du sujet : une nouvelle gare avec un quai, reliée à deux chemins de fer d'une et deux voies. */
class ScenarioCartographieTest {
    @Test
    void scenario_1() {
        CartographieService service = new CartographieServiceImpl();

        Gare gare = service.creerGare("B", 1);
        CheminDeFer ab = service.creerCheminDeFer("AB", 80);
        service.ajouterVoie("AB", 1, 160);
        service.associerGare("AB", "B");
        CheminDeFer bc = service.creerCheminDeFer("BC", 120);
        service.ajouterVoie("BC", 1, 160);
        service.ajouterVoie("BC", 2, 220);
        service.associerGare("BC", "B");

        assertEquals(1, gare.getNombreQuais());
        assertEquals(1, ab.getVoies().size());
        assertEquals(2, bc.getVoies().size());
        assertTrue(ab.getExtremites().contains(gare));
        assertTrue(bc.getExtremites().contains(gare));
        assertEquals(200, service.calculerDistance(List.of(ab, bc)));
    }
}
