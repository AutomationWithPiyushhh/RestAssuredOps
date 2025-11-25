package api.test;


import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints2;
import api.payload.User;
import io.restassured.response.Response;

/**
 * Test class designed to validate CRUD operations on the User module of the
 * PetStore API. This class uses TestNG and Rest-Assured to perform API testing
 * and JavaFaker to dynamically generate random test data for each execution.
 */
public class UserTest2 {

	/** Faker instance used for generating random user data */
	Faker faker;

	/** Payload object representing the request body for user operations */
	User userPayload;

	public Logger logger;
	
	/**
	 * Initializes the test setup before executing any test method. Generates random
	 * values for User fields and prepares the user payload.
	 */
	@BeforeClass
	public void setUp() {
		faker = new Faker();
		userPayload = new User();

		userPayload.setId(faker.idNumber().hashCode());
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setUsername(faker.name().username());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));
		userPayload.setPhone(faker.phoneNumber().cellPhone());

//        logs
		logger = LogManager.getLogger(this.getClass());
		
	}

	/**
	 * Test to validate that a new user can be successfully created through the API.
	 * Logs the complete response and verifies HTTP 200 as the success status.
	 */
	@Test
	public void testPostUser() {
		Response res = UserEndpoints2.createUser(userPayload);
		res.then().log().all();

		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("============================Created user============================");;
	}

	/**
	 * Test to validate that an existing user can be retrieved using their username.
	 * Depends on the successful execution of {@code testPostUser}.
	 *
	 * Logs the response and verifies HTTP 200 as a successful fetch.
	 */
	@Test(dependsOnMethods = "testPostUser")
	public void testGetUserByName() {
		Response res = UserEndpoints2.readUser(this.userPayload.getUsername());
		res.then().log().all();

		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("============================fetched user============================");
	}

	/**
	 * Test to validate successful update of an existing user. Modifies some fields
	 * using Faker to simulate a realistic update, sends a PUT request, and then
	 * fetches the user again to verify the update.
	 *
	 * Depends on {@code testGetUserByName}.
	 */
	@Test(dependsOnMethods = "testGetUserByName")
	public void testUpdateUserByName() {

		userPayload.setUsername(faker.name().username());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password(5, 10));

		Response res = UserEndpoints2.updateUser(this.userPayload.getUsername(), userPayload);
		res.then().log().body();

		Assert.assertEquals(res.getStatusCode(), 200);

		Response resAfterUpdate = UserEndpoints2.readUser(this.userPayload.getUsername());
		Assert.assertEquals(resAfterUpdate.getStatusCode(), 200);

		logger.info("============================Updated user============================");
	}

	/**
	 * Test to validate that a user can be deleted using their username. Logs the
	 * full response and checks for a successful 200 return code.
	 *
	 * Depends on {@code testUpdateUserByName}.
	 */
	@Test(dependsOnMethods = "testUpdateUserByName")
	public void testDeleteUserByName() {
		Response res = UserEndpoints2.deleteUser(this.userPayload.getUsername());
		res.then().log().all();

		Assert.assertEquals(res.getStatusCode(), 200);
		logger.info("============================Deleted user============================");
	}
}
