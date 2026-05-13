package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class ListMoviesPage {

    private final Page page;
    private final Locator moviesOverview;

    public ListMoviesPage(Page page) {
        this.page = page;
        this.moviesOverview = page.locator("main ul > li");
    }

    public int getNumberOfMovies() {
        return moviesOverview.count();
    }
}