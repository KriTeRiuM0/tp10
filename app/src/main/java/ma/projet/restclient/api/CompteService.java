package ma.projet.restclient.api;

import java.util.List;

import ma.projet.restclient.entities.*;
import retrofit2.Call;
import retrofit2.http.*;

/**
 * Interface Retrofit définissant les endpoints de l'API bancaire.
 */
public interface CompteService {

        /**
         * Récupère tous les comptes au format JSON.
         */
        @GET("banque/comptes")
        @Headers({
                        "Accept: application/json",
                        "Content-Type: application/json"
        })
        Call<List<Compte>> getAllCompteJson();

        /**
         * Récupère tous les comptes au format XML.
         */
        @GET("banque/comptes")
        @Headers({
                        "Accept: application/xml",
                        "Content-Type: application/xml"
        })
        Call<CompteList> getAllCompteXml();

        /**
         * Recherche un compte par son identifiant.
         */
        @GET("banque/comptes/{id}")
        @Headers("Accept: application/json")
        Call<Compte> getCompteById(@Path("id") Long id);

        /**
         * Crée un nouveau compte.
         */
        @POST("banque/comptes")
        @Headers({
                        "Accept: application/json",
                        "Content-Type: application/json"
        })
        Call<Compte> addCompte(@Body Compte compte);

        /**
         * Met à jour un compte existant.
         */
        @PUT("banque/comptes/{id}")
        @Headers({
                        "Accept: application/json",
                        "Content-Type: application/json"
        })
        Call<Compte> updateCompte(@Path("id") Long id, @Body Compte compte);

        /**
         * Supprime un compte.
         */
        @DELETE("banque/comptes/{id}")
        Call<Void> deleteCompte(@Path("id") Long id);
}