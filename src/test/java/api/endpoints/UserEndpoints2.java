package api.endpoints;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

/**
 * This class contains the implementations of CRUD operations for the User
 * module. Each method in this class interacts with the corresponding API from
 * the PetStore Swagger application and returns server responses for assertion
 * and validation.
 */
public class UserEndpoints2 {

	static String base = getURL().getString("BASE"); 
	
	static ResourceBundle getURL() {
		ResourceBundle routes = ResourceBundle.getBundle("routes");
		return routes;
	}

	/**
	 * Sends a POST request to create a new user.
	 *
	 * @param payload User object containing request data
	 * @return Response returned by the REST API
	 */
	public static Response createUser(User payload) {
		String post_url = getURL().getString("POST");
				
		Response res = 
				given()
					.contentType(ContentType.JSON).accept(ContentType.JSON).body(payload)
					.baseUri(base)
				.when()
					.post(post_url);

		return res;
	}

	/**
	 * Sends a GET request to fetch user details using the username.
	 *
	 * @param username Name of the user to be retrieved
	 * @return Response returned by the REST API
	 */
	public static Response readUser(String username) {
		String get_url = getURL().getString("GET");
		Response res = 
				given().
					pathParam("username", username)
					.baseUri(base)
				.when()
					.get(get_url);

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
		String put_url = getURL().getString("PUT");
		Response res = 
				given()
					.contentType(ContentType.JSON)
					.accept(ContentType.JSON)
					.pathParam("username", username)
					.body(payload)
					.baseUri(base)
				.when()
					.put(put_url);

		return res;
	}

	/**
	 * Sends a DELETE request to remove a user from the system.
	 *
	 * @param username Username of the user to be deleted
	 * @return Response returned by the REST API
	 */
	public static Response deleteUser(String username) {
		String delete_url = getURL().getString("DELETE");
		Response res = 
				given()
				.pathParam("username", username)
				.baseUri(base).when()
				.delete(delete_url);

		return res;
	}
}
