package ma.projet.restclient.config;

import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.simplexml.SimpleXmlConverterFactory;

import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;

/**
 * Configuration du client HTTP Retrofit.
 * Gère les instances pour JSON et XML.
 */
public final class RetrofitClient {

    // URL du serveur backend
    private static final String BASE_URL = "http://192.168.1.107:8082/";

    // Timeouts en secondes
    private static final int CONNECT_TIMEOUT = 30;
    private static final int READ_TIMEOUT = 30;

    // Instances singleton
    private static Retrofit retrofitJson = null;
    private static Retrofit retrofitXml = null;

    private RetrofitClient() {
        // Constructeur privé - pattern singleton
    }

    /**
     * Obtient le client Retrofit pour le format spécifié.
     * 
     * @param format "JSON" ou "XML"
     * @return Instance Retrofit configurée
     */
    public static Retrofit getClient(String format) {
        if ("XML".equalsIgnoreCase(format)) {
            return getXmlClient();
        }
        return getJsonClient();
    }

    private static Retrofit getJsonClient() {
        if (retrofitJson == null) {
            synchronized (RetrofitClient.class) {
                if (retrofitJson == null) {
                    retrofitJson = buildRetrofit(GsonConverterFactory.create());
                }
            }
        }
        return retrofitJson;
    }

    private static Retrofit getXmlClient() {
        if (retrofitXml == null) {
            synchronized (RetrofitClient.class) {
                if (retrofitXml == null) {
                    retrofitXml = buildRetrofit(SimpleXmlConverterFactory.createNonStrict());
                }
            }
        }
        return retrofitXml;
    }

    private static Retrofit buildRetrofit(retrofit2.Converter.Factory converter) {
        return new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(createHttpClient())
                .addConverterFactory(converter)
                .build();
    }

    private static OkHttpClient createHttpClient() {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);

        return new OkHttpClient.Builder()
                .connectTimeout(CONNECT_TIMEOUT, TimeUnit.SECONDS)
                .readTimeout(READ_TIMEOUT, TimeUnit.SECONDS)
                .addInterceptor(loggingInterceptor)
                .build();
    }
}