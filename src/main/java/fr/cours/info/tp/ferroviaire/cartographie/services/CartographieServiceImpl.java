package fr.cours.info.tp.ferroviaire.cartographie.services;

import fr.cours.info.tp.ferroviaire.cartographie.exceptions.CartographieException;
import fr.cours.info.tp.ferroviaire.cartographie.models.Gare;
import fr.cours.info.tp.ferroviaire.cartographie.models.Reseau;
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
        reseau.getGares().remove(trouverGare(nom));
    }

    @Override
    public Optional<Gare> rechercherGare(String nom) {
        return reseau.getGares().stream().filter(gare -> gare.getNom().equals(nom)).findFirst();
    }

    @Override
    public List<Gare> listerGares() {
        return List.copyOf(reseau.getGares());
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
