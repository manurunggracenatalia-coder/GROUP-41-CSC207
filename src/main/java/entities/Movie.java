
package entities;

/**
 * Represents a movie with its name, description, rating,
 * release date, movie ID, and poster path.
 */
public class Movie {

    /** The name of the movie. */
    private final String name;

    /** The description of the movie. */
    private final String description;

    /** The rating of the movie. */
    private final int rating;

    /** The release date of the movie. */
    private final String releaseDate;

    /** The unique ID of the movie. */
    private final int movieID;

    /** The poster URL of the movie. */
    private final String posterPath;

    /**
     * Creates a new movie with the given movie information.
     *
     * @param movieName the name of the movie
     * @param movieRating the rating of the movie
     * @param movieDescription the description of the movie
     * @param movieReleaseDate the release date of the movie
     * @param id the unique ID of the movie
     * @param path the poster path of the movie
     * @throws IllegalArgumentException if the name is empty
     */
    public Movie(final String movieName,
                 final int movieRating,
                 final String movieDescription,
                 final String movieReleaseDate,
                 final int id,
                 final String path) {
        if ("".equals(movieName)) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = movieName;
        this.rating = movieRating;
        this.description = movieDescription;
        this.releaseDate = movieReleaseDate;
        this.movieID = id;
        this.posterPath =
                "https://image.tmdb.org/t/p/w500" + path;
    }

    /**
     * Creates a new movie with a default rating of zero.
     *
     * @param movieName the name of the movie
     * @param movieDescription the description of the movie
     * @param movieReleaseDate the release date of the movie
     * @param id the unique ID of the movie
     * @param path the poster path of the movie
     * @throws IllegalArgumentException if the name is empty
     */
    public Movie(final String movieName,
                 final String movieDescription,
                 final String movieReleaseDate,
                 final int id,
                 final String path) {
        if ("".equals(movieName)) {
            throw new IllegalArgumentException("Name cannot be empty");
        }

        this.name = movieName;
        this.rating = 0;
        this.description = movieDescription;
        this.releaseDate = movieReleaseDate;
        this.movieID = id;
        this.posterPath =
                "https://image.tmdb.org/t/p/w500" + path;
    }

    /**
     * Returns the name of the movie.
     *
     * @return the movie name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the release date of the movie.
     *
     * @return the movie release date
     */
    public String getReleaseDate() {
        return releaseDate;
    }

    /**
     * Returns the description of the movie.
     *
     * @return the movie description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Returns the rating of the movie.
     *
     * @return the movie rating
     */
    public int getRating() {
        return rating;
    }

    /**
     * Returns the unique ID of the movie.
     *
     * @return the movie ID
     */
    public int getMovieID() {
        return movieID;
    }

    /**
     * Returns the poster URL of the movie.
     *
     * @return the movie poster URL
     */
    public String getPosterPath() {
        return posterPath;
    }
}
