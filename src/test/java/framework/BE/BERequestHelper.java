package framework.BE;

import io.restassured.http.ContentType;

import static constants.RequestConstants.MOZILLA_HEADER;
import static io.restassured.RestAssured.given;
import static org.apache.hc.core5.http.HttpHeaders.USER_AGENT;

public class BERequestHelper {
    public static String getAsString(String url) {
        return given()
                .header(USER_AGENT, MOZILLA_HEADER)
                .when()
                .get(url)
                .then()
                .assertThat().statusCode(200)
                .extract().asString();
    }

    public static String getAsPrettyString(String url) {
        return given()
                .when()
                .get(url)
                .then()
                .assertThat().statusCode(200)
                .extract().asPrettyString();
    }

    public static Integer getAndReturnResponseStatusCode(String url) {
        return given()
                .when()
                .get(url)
                .then()
                .extract().response().andReturn().statusCode();
    }

    public static <T> T getAndReturnObject(String url, Class<T> responseClass) {
        return given()
                .when()
                .get(url)
                .then()
                .assertThat().contentType(ContentType.JSON)
                .assertThat().statusCode(200)
                .extract().as(responseClass);
    }
}
