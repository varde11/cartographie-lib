package fr.cours.info.tp.ferroviaire.cartographie.services;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.Aiguillage;
import fr.cours.info.tp.ferroviaire.cartographie.models.CheminDeFer;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import fr.cours.info.tp.ferroviaire.cartographie.models.Jonction;
import fr.cours.info.tp.ferroviaire.cartographie.models.Reseau;
import fr.cours.info.tp.ferroviaire.cartographie.models.Voie;
import java.util.List;
import java.util.Optional;

/**
 * Implémentation en mémoire de {@link CartographieService}.
 */
public class CartographieServiceImpl implements CartographieService {
    private final Reseau reseau = new Reseau();

    /**
     * Crée le service avec un réseau vide.
     */
    public CartographieServiceImpl() {
    }

    @Override
    public Gare creerGare(String nom, int nombreQuais) {
        verifierGare(nom, nombreQuais);
        verifierNomLibre(nom);
        Gare gare = new Gare(nom, nombreQuais);
        reseau.getGares().add(gare);
        return gare;
    }

    @Override
    public Gare modifierGare(String nom, String nouveauNom, int nombreQuais) {
        Gare gare = trouverGare(nom);
        verifierGare(nouveauNom, nombreQuais);
        if (!nouveauNom.equals(nom)) {
            verifierNomLibre(nouveauNom);
        }
        gare.setNom(nouveauNom);
        gare.setNombreQuais(nombreQuais);
        return gare;
    }

    @Override
    public void supprimerGare(String nom) {
        Gare gare = trouverGare(nom);
        verifier(reseau.getCheminsDeFer().stream().noneMatch(chemin -> chemin.getExtremites().contains(gare)),
                "La gare est encore reliée à un chemin de fer : " + nom);
        reseau.getGares().remove(gare);
    }

    @Override
    public Optional<Gare> rechercherGare(String nom) {
        return reseau.getGares().stream().filter(gare -> gare.getNom().equals(nom)).findFirst();
    }

    @Override
    public List<Gare> listerGares() {
        return List.copyOf(reseau.getGares());
    }

    @Override
    public CheminDeFer creerCheminDeFer(String id, double distanceKm) {
        verifier(id != null && !id.isBlank(), "L'identifiant du chemin de fer est obligatoire");
        verifierDistance(distanceKm);
        verifier(rechercherChemin(id).isEmpty(), "Un chemin de fer porte déjà cet identifiant : " + id);
        CheminDeFer chemin = new CheminDeFer(id, distanceKm);
        reseau.getCheminsDeFer().add(chemin);
        return chemin;
    }

    @Override
    public CheminDeFer modifierCheminDeFer(String id, double distanceKm) {
        CheminDeFer chemin = trouverChemin(id);
        verifierDistance(distanceKm);
        chemin.setDistanceKm(distanceKm);
        return chemin;
    }

    @Override
    public void supprimerCheminDeFer(String id) {
        CheminDeFer chemin = trouverChemin(id);
        chemin.getVoies().forEach(this::supprimerAiguillages);
        reseau.getCheminsDeFer().remove(chemin);
        chemin.getExtremites().stream()
                .filter(Jonction.class::isInstance)
                .forEach(jonction -> reseau.getCheminsDeFer()
                        .forEach(autre -> autre.getExtremites().remove(jonction)));
    }

    @Override
    public List<CheminDeFer> listerCheminsDeFer() {
        return List.copyOf(reseau.getCheminsDeFer());
    }

    @Override
    public Voie ajouterVoie(String idChemin, int numero, int vitesseMaxKmh) {
        CheminDeFer chemin = trouverChemin(idChemin);
        verifier(vitesseMaxKmh > 0, "La vitesse maximale doit être positive");
        verifier(rechercherVoie(chemin, numero).isEmpty(), "Ce numéro de voie est déjà pris : " + numero);
        Voie voie = new Voie(chemin, numero, vitesseMaxKmh);
        chemin.getVoies().add(voie);
        return voie;
    }

    @Override
    public void supprimerVoie(String idChemin, int numero) {
        CheminDeFer chemin = trouverChemin(idChemin);
        Voie voie = rechercherVoie(chemin, numero)
                .orElseThrow(() -> new CartographieException("Voie inconnue : " + numero));
        supprimerAiguillages(voie);
        chemin.getVoies().remove(voie);
    }

    @Override
    public Aiguillage creerAiguillage(Voie origine, Voie destination) {
        verifier(estDansLeReseau(origine) && estDansLeReseau(destination), "Voie absente du réseau");
        verifier(origine != destination, "Un aiguillage relie deux voies différentes");
        CheminDeFer depart = origine.getCheminDeFer();
        CheminDeFer arrivee = destination.getCheminDeFer();
        verifier(depart == arrivee || depart.touche(arrivee), "Les deux voies n'ont aucun point commun");
        Aiguillage aiguillage = new Aiguillage(origine, destination);
        verifier(!reseau.getAiguillages().contains(aiguillage), "Cet aiguillage existe déjà");
        reseau.getAiguillages().add(aiguillage);
        return aiguillage;
    }

    @Override
    public void associerGare(String idChemin, String nomGare) {
        CheminDeFer chemin = trouverChemin(idChemin);
        Gare gare = trouverGare(nomGare);
        verifierExtremiteLibre(chemin);
        verifier(!chemin.getExtremites().contains(gare), "La gare est déjà rattachée à ce chemin de fer");
        chemin.getExtremites().add(gare);
    }

    @Override
    public Jonction associerChemins(String idChemin1, String idChemin2) {
        CheminDeFer chemin1 = trouverChemin(idChemin1);
        CheminDeFer chemin2 = trouverChemin(idChemin2);
        verifier(chemin1 != chemin2, "Un chemin de fer ne peut pas être raccordé à lui-même");
        verifierExtremiteLibre(chemin1);
        verifierExtremiteLibre(chemin2);
        Jonction jonction = reseau.creerJonction();
        chemin1.getExtremites().add(jonction);
        chemin2.getExtremites().add(jonction);
        return jonction;
    }

    private Optional<CheminDeFer> rechercherChemin(String id) {
        return reseau.getCheminsDeFer().stream().filter(chemin -> chemin.getId().equals(id)).findFirst();
    }

    private CheminDeFer trouverChemin(String id) {
        return rechercherChemin(id)
                .orElseThrow(() -> new CartographieException("Chemin de fer inconnu : " + id));
    }

    private static Optional<Voie> rechercherVoie(CheminDeFer chemin, int numero) {
        return chemin.getVoies().stream().filter(voie -> voie.getNumero() == numero).findFirst();
    }

    private boolean estDansLeReseau(Voie voie) {
        return voie != null && reseau.getCheminsDeFer().stream().anyMatch(chemin -> chemin.getVoies().contains(voie));
    }

    private void supprimerAiguillages(Voie voie) {
        reseau.getAiguillages()
                .removeIf(aiguillage -> aiguillage.origine() == voie || aiguillage.destination() == voie);
    }

    private static void verifierDistance(double distanceKm) {
        verifier(distanceKm > 0 && Double.isFinite(distanceKm), "La distance doit être positive");
    }

    private static void verifierExtremiteLibre(CheminDeFer chemin) {
        verifier(chemin.aUneExtremiteLibre(), "Aucune extrémité libre sur le chemin de fer " + chemin.getId());
    }

    private Gare trouverGare(String nom) {
        return rechercherGare(nom).orElseThrow(() -> new CartographieException("Gare inconnue : " + nom));
    }

    private void verifierNomLibre(String nom) {
        verifier(rechercherGare(nom).isEmpty(), "Une gare porte déjà ce nom : " + nom);
    }

    private static void verifierGare(String nom, int nombreQuais) {
        verifier(nom != null && !nom.isBlank(), "Le nom de la gare est obligatoire");
        verifier(nombreQuais >= 1, "Une gare a au moins un quai");
    }

    private static void verifier(boolean condition, String message) {
        if (!condition) {
            throw new CartographieException(message);
        }
    }
}
