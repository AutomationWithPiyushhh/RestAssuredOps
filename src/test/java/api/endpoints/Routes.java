package api.endpoints;

/**
 * The Routes class centralizes all API endpoint paths used in the test framework.
 * It follows the concept of URL management to ensure that any change in endpoint
 * structure is maintained at a single location, improving reusability and reducing
 * duplication.
 *
 * Swagger Base URL: https://petstore.swagger.io
 *
 * Available User APIs:
 * POST   https://petstore.swagger.io/v2/user
 * GET    https://petstore.swagger.io/v2/user/{username}
 * PUT    https://petstore.swagger.io/v2/user/{username}
 * DELETE https://petstore.swagger.io/v2/user/{username}
 */
public class Routes {

    /** Base URL of the PetStore Swagger API */
    public static String base_url = "https://petstore.swagger.io/v2";

    // User module endpoints

    /** Endpoint for creating a user */
    public static String post_url = "/user";

    /** Endpoint for retrieving a user by username */
    public static String get_url = "/user/{username}";

    /** Endpoint for updating an existing user */
    public static String update_url = "/user/{username}";

    /** Endpoint for deleting a user by username */
    public static String delete_url = "/user/{username}";

    // Store module
    // Here you will create Store module URL's

    // Pet module
    // Here you will create Pet module URL's
}
