package frontend;

import common.BaseTest;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pages.ListMoviesPage;
import pages.WelcomePage;

public class FrontEndTests extends BaseTest {

    private WelcomePage welcomePage;
    private ListMoviesPage listMoviesPage;

    @BeforeEach
    public void setup() {
        welcomePage = new WelcomePage(page);
        listMoviesPage = new ListMoviesPage(page);
    }

    @Test
    public void givenIGoToListMoviesPage_thenISeeMovies() {
        welcomePage.startMoviesMock();
        welcomePage.navigate();
        welcomePage.clickListMovies();
        int numberOfMovies = listMoviesPage.getNumberOfMovies();
        assert(numberOfMovies > 0);
    }

    @Test
    public void givenIGoToListMoviesPage_whenThereIsServerError_thenISeeNoMovies() {
        welcomePage.startMoviesMockWithServerError();
        welcomePage.navigate();
        welcomePage.clickListMovies();
        int numberOfMovies = listMoviesPage.getNumberOfMovies();
        assert(numberOfMovies == 0);
    }
}
