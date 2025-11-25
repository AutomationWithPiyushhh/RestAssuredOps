package api.endpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * This class contains the implementations of CRUD operations for the User module.
 * Each method in this class interacts with the corresponding API from the PetStore
 * Swagger application and returns server responses for assertion and validation.
 */
public class UserEndpoints {

    /**
     * Sends a POST request to create a new user.
     *
     * @param payload User object containing request data
     * @return Response returned by the REST API
     */
    public static Response createUser(User payload) {
        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .baseUri(Routes.base_url)
        .when()
                .post(Routes.post_url);

        return res;
    }

    /**
     * Sends a GET request to fetch user details using the username.
     *
     * @param username Name of the user to be retrieved
     * @return Response returned by the REST API
     */
    public static Response readUser(String username) {
        Response res = given()
                .pathParam("username", username)
                .baseUri(Routes.base_url)
        .when()
                .get(Routes.get_url);

        return res;
    }

    /**
     * Sends a PUT request to update an existing user.
     *
     * @param username Username of the user being updated
     * @param payload  Updated user details
     * @return Response returned by the REST API
     */
    public static Response updateUser(String username, User payload) {
        Response res = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("username", username)
                .body(payload)
                .baseUri(Routes.base_url)
        .when()
                .put(Routes.update_url);

        return res;
    }

    /**
     * Sends a DELETE request to remove a user from the system.
     *
     * @param username Username of the user to be deleted
     * @return Response returned by the REST API
     */
    public static Response deleteUser(String username) {
        Response res = given()
                .pathParam("username", username)
                .baseUri(Routes.base_url)
        .when()
                .delete(Routes.delete_url);

        return res;
    }
}
