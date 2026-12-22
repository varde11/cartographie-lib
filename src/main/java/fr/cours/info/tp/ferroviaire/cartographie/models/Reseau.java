package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Réseau ferroviaire : regroupe tous les éléments de la cartographie.
 */
public class Reseau {
    private final List<Gare> gares = new ArrayList<>();
    private final List<CheminDeFer> cheminsDeFer = new ArrayList<>();
    private final List<Aiguillage> aiguillages = new ArrayList<>();
    private int nombreJonctionsCreees;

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

    /**
     * Donne les chemins de fer du réseau.
     *
     * @return la liste modifiable des chemins de fer
     */
    public List<CheminDeFer> getCheminsDeFer() {
        return cheminsDeFer;
    }

    /**
     * Donne les aiguillages du réseau.
     *
     * @return la liste modifiable des aiguillages
     */
    public List<Aiguillage> getAiguillages() {
        return aiguillages;
    }

    /**
     * Crée une jonction avec un identifiant unique dans le réseau.
     *
     * @return la nouvelle jonction
     */
    public Jonction creerJonction() {
        nombreJonctionsCreees++;
        return new Jonction("J" + nombreJonctionsCreees);
    }
}
