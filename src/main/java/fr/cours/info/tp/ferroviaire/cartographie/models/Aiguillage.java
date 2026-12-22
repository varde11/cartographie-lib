package fr.cours.info.tp.ferroviaire.cartographie.models;

/**
 * Jonction entre deux voies, qui permet à un train de passer de l'une à l'autre.
 *
 * @param origine la voie quittée
 * @param destination la voie rejointe
 */
public record Aiguillage(Voie origine, Voie destination) {
}
