package ma.projet.restclient.entities;

import org.simpleframework.xml.Element;
import org.simpleframework.xml.Root;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Objects;

/**
 * Modèle représentant un compte bancaire pour l'application Android.
 */
@Root(name = "item", strict = false)
public class Compte {

    @Element(name = "id", required = false)
    private Long id;

    @Element(name = "solde")
    private double solde;

    @Element(name = "type")
    private String type;

    @Element(name = "dateCreation", required = false)
    private String dateCreation;

    // Formatage monétaire
    private static final NumberFormat FORMATEUR_MONNAIE = NumberFormat.getCurrencyInstance(new Locale("fr", "MA"));

    public Compte() {
        // Constructeur requis pour la désérialisation
    }

    public Compte(Long id, double solde, String type, String dateCreation) {
        this.id = id;
        this.solde = solde;
        this.type = type;
        this.dateCreation = dateCreation;
    }

    // Factory method pour créer un nouveau compte
    public static Compte creerNouveau(double montant, String categorie) {
        return new Compte(null, montant, categorie, null);
    }

    // Getters
    public Long getId() {
        return id;
    }

    public double getSolde() {
        return solde;
    }

    public String getType() {
        return type;
    }

    public String getDateCreation() {
        return dateCreation;
    }

    // Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setSolde(double solde) {
        this.solde = solde;
    }

    public void setType(String type) {
        this.type = type;
    }

    public void setDateCreation(String dateCreation) {
        this.dateCreation = dateCreation;
    }

    // Méthodes utilitaires
    public String obtenirSoldeFormate() {
        return FORMATEUR_MONNAIE.format(solde);
    }

    public boolean estTypeEpargne() {
        return "EPARGNE".equalsIgnoreCase(type);
    }

    public boolean estTypeCourant() {
        return "COURANT".equalsIgnoreCase(type);
    }

    public boolean estSoldePositif() {
        return solde > 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o)
            return true;
        if (o == null || getClass() != o.getClass())
            return false;
        Compte compte = (Compte) o;
        return Objects.equals(id, compte.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("Compte[%d] %s: %s (%s)",
                id, type, obtenirSoldeFormate(), dateCreation);
    }
}