package services.movies;

import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.http.ContentType.JSON;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class GetMoviesTest {
    private static final String BASEURL = "http://localhost:4243/api/movies";

    @Test
    public void givenISearchOneMovie_thenIFindTheMovie() {
        var response = RestAssured
                .given().baseUri(BASEURL).accept(JSON).queryParam("search","From Russia with Love")
                .when().get()
                .then().contentType("text/html").statusCode(200).extract().response();
        String title = response.jsonPath().getString("title[0]");
        assertEquals("From Russia with Love", title);
        int year = response.jsonPath().getInt("year[0]");
        assertEquals(1963, year);
    }

    @Test
    public void givenISearchANonStoredMovie_ThenIGetError404() {
        RestAssured
                .given().baseUri(BASEURL).accept(JSON).queryParam("search","Pulp Fiction")
                .when().get()
                .then().statusCode(404);
    }
}
