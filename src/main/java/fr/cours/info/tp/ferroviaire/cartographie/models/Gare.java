package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Gare du réseau ferroviaire, identifiée par son nom et dotée d'un ou plusieurs quais.
 */
public class Gare {
    private String nom;
    private int nombreQuais;

    /**
     * Donne le nom de la gare.
     *
     * @return le nom de la gare
     */
    public String getNom() {
        return nom;
    }

    /**
     * Change le nom de la gare.
     *
     * @param nom le nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Donne le nombre de quais de la gare.
     *
     * @return le nombre de quais
     */
    public int getNombreQuais() {
        return nombreQuais;
    }

    /**
     * Change le nombre de quais de la gare.
     *
     * @param nombreQuais le nouveau nombre de quais
     */
    public void setNombreQuais(int nombreQuais) {
        this.nombreQuais = nombreQuais;
    }
}
