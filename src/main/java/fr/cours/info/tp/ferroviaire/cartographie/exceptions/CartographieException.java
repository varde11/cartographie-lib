package fr.cours.info.tp.ferroviaire.cartographie.exceptions;

/**
 * Signale une opération impossible sur le réseau (élément inconnu, doublon, valeur invalide...).
 */
public class CartographieException extends RuntimeException {
    /**
     * Crée l'exception.
     *
     * @param message l'explication de l'erreur
     */
    public CartographieException(String message) {
        super(message);
    }
}
