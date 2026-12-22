package fr.cours.info.tp.ferroviaire.cartographie.models;

import java.util.ArrayList;
import java.util.List;

/**
 * Chemin de fer d'une distance donnée, constitué de voies et rattaché à deux extrémités au plus.
 */
public class CheminDeFer {
    /** Nombre maximal d'extrémités d'un chemin de fer. */
    public static final int NOMBRE_EXTREMITES = 2;

    private final String id;
    private double distanceKm;
    private final List<Extremite> extremites = new ArrayList<>();
    private final List<Voie> voies = new ArrayList<>();

    /**
     * Crée un chemin de fer sans voie ni extrémité.
     *
     * @param id l'identifiant du chemin de fer
     * @param distanceKm la distance en kilomètres
     */
    public CheminDeFer(String id, double distanceKm) {
        this.id = id;
        this.distanceKm = distanceKm;
    }

    /**
     * Donne l'identifiant du chemin de fer.
     *
     * @return l'identifiant
     */
    public String getId() {
        return id;
    }

    /**
     * Donne la distance du chemin de fer.
     *
     * @return la distance en kilomètres
     */
    public double getDistanceKm() {
        return distanceKm;
    }

    /**
     * Change la distance du chemin de fer.
     *
     * @param distanceKm la distance en kilomètres
     */
    public void setDistanceKm(double distanceKm) {
        this.distanceKm = distanceKm;
    }

    /**
     * Donne les gares et jonctions auxquelles le chemin est rattaché.
     *
     * @return la liste modifiable des extrémités, deux au plus
     */
    public List<Extremite> getExtremites() {
        return extremites;
    }

    /**
     * Donne les voies du chemin de fer.
     *
     * @return la liste modifiable des voies
     */
    public List<Voie> getVoies() {
        return voies;
    }

    /**
     * Indique s'il reste une extrémité à rattacher.
     *
     * @return vrai si au moins une extrémité est libre
     */
    public boolean aUneExtremiteLibre() {
        return extremites.size() < NOMBRE_EXTREMITES;
    }

    /**
     * Indique si ce chemin et un autre se touchent.
     *
     * @param autre l'autre chemin de fer
     * @return vrai s'ils ont une extrémité en commun
     */
    public boolean touche(CheminDeFer autre) {
        return extremites.stream().anyMatch(autre.extremites::contains);
    }

    /**
     * Donne les extrémités opposées à celle indiquée.
     *
     * @param extremite l'extrémité par laquelle on entre
     * @return l'autre extrémité, ou une liste vide si elle est libre
     */
    public List<Extremite> extremitesOpposees(Extremite extremite) {
        return extremites.stream().filter(autre -> autre != extremite).toList();
    }
}
