package fr.cours.info.tp.ferroviaire.cartographie.services;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import java.util.List;
import java.util.Optional;

/**
 * Point d'entrée de la bibliothèque : gère la cartographie du réseau ferroviaire.
 */
public interface CartographieService {
    /**
     * Ajoute une gare au réseau.
     *
     * @param nom le nom de la gare, unique dans le réseau
     * @param nombreQuais le nombre de quais, au moins 1
     * @return la gare créée
     * @throws CartographieException si le nom est vide ou déjà pris, ou s'il y a moins d'un quai
     */
    Gare creerGare(String nom, int nombreQuais);

    /**
     * Modifie une gare.
     *
     * @param nom le nom actuel de la gare
     * @param nouveauNom le nouveau nom
     * @param nombreQuais le nouveau nombre de quais, au moins 1
     * @return la gare modifiée
     * @throws CartographieException si la gare est inconnue ou si les nouvelles valeurs sont invalides
     */
    Gare modifierGare(String nom, String nouveauNom, int nombreQuais);

    /**
     * Retire une gare du réseau.
     *
     * @param nom le nom de la gare
     * @throws CartographieException si la gare est inconnue ou encore reliée à un chemin de fer
     */
    void supprimerGare(String nom);

    /**
     * Cherche une gare par son nom.
     *
     * @param nom le nom de la gare
     * @return la gare, ou vide si elle n'existe pas
     */
    Optional<Gare> rechercherGare(String nom);

    /**
     * Liste les gares du réseau.
     *
     * @return les gares, dans leur ordre de création
     */
    List<Gare> listerGares();
}
