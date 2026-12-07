
package data_access;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import java.io.IOException;

/**
 * Makes API calls to the TMDB database based on the
 * endpoint required by each use case.
 */
public class GetMovieData {

    /** The base URL for the API call. */
    private static final String BASE_URL =
            "https://api.themoviedb.org/3/";

    /** The HTTP client used to execute API requests. */
    private final OkHttpClient client;

    /** The TMDB API access token. */
    private final String token;

    /**
     * Creates a GetMovieData instance.
     *
     * @param apiToken the API token
     * @throws IllegalArgumentException if the token is missing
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
     * Creates an API request based on the endpoint URL
     * and returns the retrieved data.
     *
     * @param endpoint the API endpoint
     * @return the retrieved API data as a string
     * @throws IOException if the API request fails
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
     * Returns the string representation of the JSON
     * retrieved from the API request.
     *
     * @param request the API request
     * @return the retrieved API data as a string
     * @throws IOException if the request fails or the body is empty
     */
    private String executeRequest(final Request request)
            throws IOException {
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
