package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Voie d'un chemin de fer. Elle peut servir dans les deux sens, mais dans un seul sens à un instant donné.
 */
public class Voie {
    private final CheminDeFer cheminDeFer;
    private final int numero;
    private final int vitesseMaxKmh;

    /**
     * Crée une voie.
     *
     * @param cheminDeFer le chemin de fer auquel la voie appartient
     * @param numero le numéro de la voie sur ce chemin de fer
     * @param vitesseMaxKmh la vitesse maximale autorisée, en km/h
     */
    public Voie(CheminDeFer cheminDeFer, int numero, int vitesseMaxKmh) {
        this.cheminDeFer = cheminDeFer;
        this.numero = numero;
        this.vitesseMaxKmh = vitesseMaxKmh;
    }

    /**
     * Donne le chemin de fer de la voie.
     *
     * @return le chemin de fer
     */
    public CheminDeFer getCheminDeFer() {
        return cheminDeFer;
    }

    /**
     * Donne le numéro de la voie.
     *
     * @return le numéro
     */
    public int getNumero() {
        return numero;
    }

    /**
     * Donne la vitesse maximale autorisée.
     *
     * @return la vitesse en km/h
     */
    public int getVitesseMaxKmh() {
        return vitesseMaxKmh;
    }
}
