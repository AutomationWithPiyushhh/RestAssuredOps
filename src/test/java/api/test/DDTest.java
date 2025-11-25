package api.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import api.endpoints.UserEndpoints;
import api.payload.User;
import io.restassured.response.Response;

public class DDTest {

	@Test(priority = 1, dataProvider = "Data", dataProviderClass = api.utilities.DataProviderUtility.class)
	public void testPostuser(String userID, String userName, String fname, String lname, String useremail, String pwd,
			String ph) {
		User userPayload = new User();

		userPayload.setId(Integer.parseInt(userID));
		userPayload.setUsername(userName);
		userPayload.setFirstName(fname);
		userPayload.setLastName(lname);
		userPayload.setEmail(useremail);
		userPayload.setPassword(pwd);
		userPayload.setPhone(ph);

		Response response = UserEndpoints.createUser(userPayload);
		Assert.assertEquals(response.getStatusCode(), 200);
	}

	
	@Test(priority = 2, dataProvider = "Usernames", dataProviderClass = api.utilities.DataProviderUtility.class)
	public void testGetUser(String un) {
		Response res = UserEndpoints.readUser(un);
		Assert.assertEquals(res.getStatusCode(), 200);
	}
	
	@Test(priority = 3, dataProvider = "Usernames", dataProviderClass = api.utilities.DataProviderUtility.class)
	public void testDeleteUser(String un) {
		Response res = UserEndpoints.deleteUser(un);
		Assert.assertEquals(res.getStatusCode(), 200);
	}
}
