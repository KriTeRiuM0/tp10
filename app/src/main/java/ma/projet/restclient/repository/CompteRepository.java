package ma.projet.restclient.repository;

import ma.projet.restclient.api.*;
import ma.projet.restclient.entities.*;
import ma.projet.restclient.config.*;

import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

/**
 * Repository gérant les appels API pour les comptes bancaires.
 */
public class CompteRepository {

    private final CompteService serviceComptes;
    private final String formatDonnees;

    /**
     * Initialise le repository avec le format de données.
     * 
     * @param formatType "JSON" ou "XML"
     */
    public CompteRepository(String formatType) {
        this.serviceComptes = RetrofitClient.getClient(formatType).create(CompteService.class);
        this.formatDonnees = formatType;
    }

    /**
     * Récupère tous les comptes.
     */
    public void getAllCompte(Callback<List<Compte>> callback) {
        if (estFormatJson()) {
            executerAppelJson(callback);
        } else {
            executerAppelXml(callback);
        }
    }

    private boolean estFormatJson() {
        return "JSON".equalsIgnoreCase(formatDonnees);
    }

    private void executerAppelJson(Callback<List<Compte>> callback) {
        Call<List<Compte>> appel = serviceComptes.getAllCompteJson();
        appel.enqueue(callback);
    }

    private void executerAppelXml(final Callback<List<Compte>> callback) {
        Call<CompteList> appel = serviceComptes.getAllCompteXml();
        appel.enqueue(new AdaptateurXmlCallback(callback));
    }

    /**
     * Récupère un compte par son ID.
     */
    public void getCompteById(Long identifiant, Callback<Compte> callback) {
        Call<Compte> appel = serviceComptes.getCompteById(identifiant);
        appel.enqueue(callback);
    }

    /**
     * Ajoute un nouveau compte.
     */
    public void addCompte(Compte compte, Callback<Compte> callback) {
        Call<Compte> appel = serviceComptes.addCompte(compte);
        appel.enqueue(callback);
    }

    /**
     * Met à jour un compte existant.
     */
    public void updateCompte(Long identifiant, Compte compte, Callback<Compte> callback) {
        Call<Compte> appel = serviceComptes.updateCompte(identifiant, compte);
        appel.enqueue(callback);
    }

    /**
     * Supprime un compte.
     */
    public void deleteCompte(Long identifiant, Callback<Void> callback) {
        Call<Void> appel = serviceComptes.deleteCompte(identifiant);
        appel.enqueue(callback);
    }

    /**
     * Adaptateur pour convertir la réponse XML en liste.
     */
    private static class AdaptateurXmlCallback implements Callback<CompteList> {
        private final Callback<List<Compte>> callbackOriginal;

        AdaptateurXmlCallback(Callback<List<Compte>> callback) {
            this.callbackOriginal = callback;
        }

        @Override
        public void onResponse(Call<CompteList> call, Response<CompteList> response) {
            if (response.isSuccessful() && response.body() != null) {
                List<Compte> comptes = response.body().getComptes();
                callbackOriginal.onResponse(null, Response.success(comptes));
            }
        }

        @Override
        public void onFailure(Call<CompteList> call, Throwable throwable) {
            callbackOriginal.onFailure(null, throwable);
        }
    }
}