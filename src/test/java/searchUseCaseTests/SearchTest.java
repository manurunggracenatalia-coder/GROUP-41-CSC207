package searchUseCaseTests;

import data_access.MovieDataAccessObject;
import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import use_case.Search.*;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SearchTest {
    /**
     * Index value of name.
     */
    private final int name = 0;

    /**
     * Index value of release date.
     */
    private final int releaseDate = 2;

    /**
     * Index value of poster path.
     */
    private final int posterPath = 4;

    /**
     * Index value of movie ID.
     */
    private final int movieID = 3;

    @Test
    void successTest() {
        SearchInputData inputData = new SearchInputData("Now you see me");
        SearchMovieDataAccessInterface searchMovieDataAccessInterface
                = new MovieDataAccessObject();

        MovieDataAccessObject testResults = new MovieDataAccessObject();
        final List<String[]> moviesOutputList
                = testResults.getMovie("Now you see me");

        String[][] outputList = new String[moviesOutputList.size()][];
        int index = 0;
        //{name, release date, poster path, movie id}

        for (String[] movie: moviesOutputList) {
            outputList[index] = new String[]{
                    movie[name],
                    movie[releaseDate],
                    "https://image.tmdb.org/t/p/w500" + movie[posterPath],
                    movie[movieID]};
            index++;
        }

        // This creates a successPresenter that tests
        // whether the test case is as we expect.
        SearchInputBoundary interactor
                = getSearchInputBoundary(
                        outputList,
                searchMovieDataAccessInterface);
        interactor.execute(inputData);
    }

    @NotNull
    private static SearchInputBoundary getSearchInputBoundary(
            final String[][] outputList,
            final SearchMovieDataAccessInterface
                    searchMovieDataAccessInterface) {
        SearchOutputBoundary successPresenter = new SearchOutputBoundary() {
            @Override
            public void prepareSuccessView(
                    final SearchOutputData searchResults) {
                assertArrayEquals(searchResults.getOutputList(), outputList);
            }

            @Override
            public void prepareFailView(final String error) {
                fail("Use case failure is unexpected.");
            }
        };

        return new SearchInteractor(
                searchMovieDataAccessInterface,
                successPresenter);
    }


    @Test
    void failureMovieDoesNotExist() {
        SearchInputData inputData = new SearchInputData("_");
        SearchMovieDataAccessInterface searchMovieDataAccessInterface
                = new MovieDataAccessObject();


        // This creates a presenter that tests
        // whether the test case is as we expect.
        SearchOutputBoundary failurePresenter = new SearchOutputBoundary() {
            @Override
            public void prepareSuccessView(
                    final SearchOutputData searchResults) {
                // this should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(final String error) {
                assertEquals("No Movies Found!", error);
            }
        };

        SearchInputBoundary interactor
                = new SearchInteractor(
                        searchMovieDataAccessInterface,
                failurePresenter);
        interactor.execute(inputData);
    }

    @Test
    void blankTitleDoesNotExist() {
        SearchInputData inputData = new SearchInputData(" ");
        SearchMovieDataAccessInterface searchMovieDataAccessInterface
                = new MovieDataAccessObject();


        // This creates a presenter that tests
        // whether the test case is as we expect.
        SearchOutputBoundary failurePresenter = new SearchOutputBoundary() {
            @Override
            public void prepareSuccessView(
                    final SearchOutputData searchResults) {
                // this should never be reached since the test case should fail
                fail("Use case success is unexpected.");
            }

            @Override
            public void prepareFailView(
                    final String error) {
                assertEquals("Please enter a valid movie title", error);
            }
        };

        SearchInputBoundary interactor
                = new SearchInteractor(
                        searchMovieDataAccessInterface,
                        failurePresenter);
        interactor.execute(inputData);
    }


}
