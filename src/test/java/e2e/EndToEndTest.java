package e2e;

import common.BaseTest;
import org.junit.jupiter.api.Test;
import pages.ListMoviesPage;
import pages.WelcomePage;

public class EndToEndTest extends BaseTest {

    @Test
    public void givenIGoToListMoviesPage_thenISeeMovies() {
        WelcomePage welcomePage = new WelcomePage(page);
        welcomePage.navigate();
        welcomePage.clickListMovies();
        ListMoviesPage listMoviesPage = new ListMoviesPage(page);
        int numberOfMovies = listMoviesPage.getNumberOfMovies();
        assert(numberOfMovies > 0);
    }
}
