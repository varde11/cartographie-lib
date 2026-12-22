package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Réseau ferroviaire : regroupe tous les éléments de la cartographie.
 */
public class Reseau {
    private final List<Gare> gares = new ArrayList<>();

    /**
     * Crée un réseau vide.
     */
    public Reseau() {
    }

    /**
     * Donne les gares du réseau.
     *
     * @return la liste modifiable des gares
     */
    public List<Gare> getGares() {
        return gares;
    }
}
