package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Route;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class WelcomePage {

    private final Page page;
    private final Locator listMoviesLink;

    private static final String BASE_URL = "http://localhost:3001/";
    private static final String MOVIES_API_PATTERN = "**/v1/proxy/movies/";

    public WelcomePage(Page page) {
        this.page = page;
        this.listMoviesLink = page.locator("text=List all movies");
    }

    public void navigate() {
        page.navigate(BASE_URL);
    }

    public void clickListMovies() {
        listMoviesLink.click();
    }

    public void startMoviesMock() {
        page.route(MOVIES_API_PATTERN, route -> {
            String movieData;
            try {
                movieData = Files.readString(Paths.get("src/main/resources/mockData/allMovies.json"));
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            route.fulfill(new Route.FulfillOptions()
                    .setStatus(200)
                    .setContentType("application/json")
                    .setBody(movieData));
        });
    }

    public void startMoviesMockWithServerError() {
        page.route(MOVIES_API_PATTERN, route -> route.fulfill(new Route.FulfillOptions()
                .setStatus(500)
                .setContentType("application/json")));
    }
}
