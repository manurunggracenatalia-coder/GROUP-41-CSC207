
package data_access;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

/**
 * The main class which makes the relevant API
 * calls to the TMDB database based on each use case's relevant
 * API url required
 */

public class GetMovieData {

    /**
     * the base URL for the API call
     */
    private static final String BASE_URL =
            "https://api.themoviedb.org/3/";

    /**
     * The OkHttpClient of the program
     */
    private final OkHttpClient client;

    /**
     * The token
     */
    private final String token;

    /**
     * The class constructor
     * @param apiToken the api token
     */

    public GetMovieData(final String apiToken) {
        if (apiToken == null || apiToken.isBlank()) {
            throw new IllegalArgumentException(
                    "TMDB token is missing");
        }

        this.client = new OkHttpClient();
        this.token = apiToken;
    }

    /**
     * Creates an API request based on endpoint
     * URL and returns the relevant String data retrieved
     * @param endpoint the relevant API call end url
     * @return the string format of API Call
     *         retrieved data
     */
    public String get(final String endpoint) throws IOException {

        String url = BASE_URL + endpoint;
        Request request = new Request.Builder()
                .url(url)
                .get()
                .addHeader("accept", "application/json")
                .addHeader("Authorization", "Bearer " + token)
                .build();

        return executeRequest(request);
    }

    /**
     * Returns the String representation of the
     * JSON retrieved from the API call made
     * @param request the API request
     * @return the string format of API Call
     * retrieved data
     */
    private String executeRequest(final Request request) throws IOException {
        try (Response response =
                     client.newCall(request).execute()) {

            if (!response.isSuccessful()) {
                throw new IOException(
                        "API request failed: " + response.code());
            }

            if (response.body() == null) {
                throw new IOException("Empty response body");
            }

            return response.body().string();
        }
    }
}
