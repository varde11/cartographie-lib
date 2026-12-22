package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.List;

/**
 * Succession de chemins de fer reliant deux gares.
 *
 * @param depart la gare de départ
 * @param arrivee la gare d'arrivée
 * @param chemins les chemins de fer, dans l'ordre de parcours
 * @param distanceKm la distance totale en kilomètres
 */
public record Itineraire(Gare depart, Gare arrivee, List<CheminDeFer> chemins, double distanceKm) {
    /**
     * Crée un itinéraire en figeant la liste des chemins.
     */
    public Itineraire {
        chemins = List.copyOf(chemins);
    }
}
