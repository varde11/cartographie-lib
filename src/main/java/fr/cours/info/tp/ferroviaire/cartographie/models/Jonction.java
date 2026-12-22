package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Point de raccord entre deux chemins de fer, sans gare.
 */
public class Jonction extends Extremite {
    private final String id;

    /**
     * Crée une jonction.
     *
     * @param id l'identifiant de la jonction
     */
    public Jonction(String id) {
        this.id = id;
    }

    /**
     * Donne l'identifiant de la jonction.
     *
     * @return l'identifiant
     */
    public String getId() {
        return id;
    }
}
