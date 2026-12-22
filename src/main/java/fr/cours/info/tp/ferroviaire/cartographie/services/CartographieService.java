package fr.cours.info.tp.ferroviaire.cartographie.services;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.Aiguillage;
import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import fr.cours.info.tp.ferroviaire.cartographie.models.Itineraire;
import fr.cours.info.tp.ferroviaire.cartographie.models.Jonction;
import fr.cours.info.tp.ferroviaire.cartographie.models.Voie;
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

    /**
     * Crée un chemin de fer, sans voie ni extrémité.
     *
     * @param id l'identifiant, unique dans le réseau
     * @param distanceKm la distance en kilomètres, strictement positive
     * @return le chemin de fer créé
     * @throws CartographieException si l'identifiant est vide ou déjà pris, ou si la distance est invalide
     */
    CheminDeFer creerCheminDeFer(String id, double distanceKm);

    /**
     * Change la distance d'un chemin de fer.
     *
     * @param id l'identifiant du chemin de fer
     * @param distanceKm la nouvelle distance en kilomètres, strictement positive
     * @return le chemin de fer modifié
     * @throws CartographieException si le chemin est inconnu ou si la distance est invalide
     */
    CheminDeFer modifierCheminDeFer(String id, double distanceKm);

    /**
     * Supprime un chemin de fer, ses voies et leurs aiguillages.
     * Les chemins qui lui étaient raccordés par une jonction retrouvent une extrémité libre.
     *
     * @param id l'identifiant du chemin de fer
     * @throws CartographieException si le chemin est inconnu
     */
    void supprimerCheminDeFer(String id);

    /**
     * Liste les chemins de fer du réseau.
     *
     * @return les chemins de fer, dans leur ordre de création
     */
    List<CheminDeFer> listerCheminsDeFer();

    /**
     * Ajoute une voie à un chemin de fer.
     *
     * @param idChemin l'identifiant du chemin de fer
     * @param numero le numéro de la voie, unique sur ce chemin
     * @param vitesseMaxKmh la vitesse maximale en km/h, strictement positive
     * @return la voie créée
     * @throws CartographieException si le chemin est inconnu, le numéro déjà pris ou la vitesse invalide
     */
    Voie ajouterVoie(String idChemin, int numero, int vitesseMaxKmh);

    /**
     * Supprime une voie et ses aiguillages.
     *
     * @param idChemin l'identifiant du chemin de fer
     * @param numero le numéro de la voie
     * @throws CartographieException si le chemin ou la voie est inconnu
     */
    void supprimerVoie(String idChemin, int numero);

    /**
     * Crée un aiguillage pour passer d'une voie à une autre.
     *
     * @param origine la voie quittée
     * @param destination la voie rejointe
     * @return l'aiguillage créé
     * @throws CartographieException si une voie n'est pas dans le réseau, si les voies sont identiques
     *     ou sans point commun, ou si l'aiguillage existe déjà
     */
    Aiguillage creerAiguillage(Voie origine, Voie destination);

    /**
     * Rattache une gare à une extrémité libre d'un chemin de fer.
     *
     * @param idChemin l'identifiant du chemin de fer
     * @param nomGare le nom de la gare
     * @throws CartographieException si le chemin ou la gare est inconnu, si aucune extrémité n'est libre
     *     ou si la gare est déjà rattachée à ce chemin
     */
    void associerGare(String idChemin, String nomGare);

    /**
     * Raccorde deux chemins de fer bout à bout, sans gare.
     *
     * @param idChemin1 l'identifiant du premier chemin
     * @param idChemin2 l'identifiant du second chemin
     * @return la jonction créée entre les deux chemins
     * @throws CartographieException si un chemin est inconnu ou sans extrémité libre, ou s'il est donné deux fois
     */
    Jonction associerChemins(String idChemin1, String idChemin2);

    /**
     * Additionne les distances d'une succession de chemins de fer.
     *
     * @param chemins les chemins de fer, dans l'ordre de parcours
     * @return la distance totale en kilomètres, 0 si la liste est vide
     * @throws CartographieException si les chemins ne se suivent pas
     */
    double calculerDistance(List<CheminDeFer> chemins);

    /**
     * Trouve l'itinéraire le plus court entre deux gares, en n'empruntant que des chemins dotés d'une voie.
     *
     * @param depart le nom de la gare de départ
     * @param arrivee le nom de la gare d'arrivée
     * @return l'itinéraire, ou vide si les gares ne sont pas reliées
     * @throws CartographieException si une gare est inconnue ou si les deux gares sont identiques
     */
    Optional<Itineraire> rechercherItineraire(String depart, String arrivee);
}
