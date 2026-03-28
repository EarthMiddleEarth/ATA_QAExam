package com.src.tests;

import com.src.api.UserAPI;
import com.src.base.BaseTest;
import java.util.List;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UserTest extends BaseTest {

    int userId;

    String name = "John Doe";
    String email = "johndoe" + System.currentTimeMillis() + "@example.com";
    String gender = "male";
    String status = "inactive";
    String nameUpdated = name+" Updated";
    String emailUpdated = "updated"+ email;


    String createPayload;


    @Test(priority = 1)
    public void createUserTest() {
        createPayload = "{\n" +
                "  \"name\": \""+name+"\",\n" +
                "  \"email\": \"" + email + "\",\n" +
                "  \"gender\": \""+gender+"\",\n" +
                "  \"status\": \""+status+"\"\n" +
                "}";

        // Verify the status code is 201.
        Response response = UserAPI.createUser(request, createPayload);
        Assert.assertEquals(response.statusCode(), 201);


        // Validate the response body matches the payload values name, email, gender, status (status must be inactive)
        Assert.assertEquals(response.jsonPath().getString("name"), name);
        Assert.assertEquals(response.jsonPath().getString("email"), email);
        Assert.assertEquals(response.jsonPath().getString("gender"), gender);
        Assert.assertEquals(response.jsonPath().getString("status"), status);



        // Validate the new user is valid by using GET request reponse compare with POST reponse body
        userId = response.jsonPath().getInt("id");
        Response getResponse = UserAPI.getUser(request, userId);
        Assert.assertEquals(getResponse.statusCode(), 200);
        Assert.assertEquals(getResponse.jsonPath().getString("email"), email);
    }

    @Test(priority = 2)
    public void getUserTest() {

        // // Verify the status code is 200.
        Response response = UserAPI.getUser(request, userId);
        Assert.assertEquals(response.statusCode(), 200);

        // Validate that the response body contains the user ID, name, and email.
        Assert.assertNotNull(response.jsonPath().get("id"));
        Assert.assertNotNull(response.jsonPath().get("name"));
        Assert.assertNotNull(response.jsonPath().get("email"));


        // Validate how many user which status = active (should be 0)
        Response activeUsers = UserAPI.getActiveUsers(request);
        activeUsers.prettyPrint();
        List<?> users = activeUsers.as(List.class);
        int count = users.size();
        Assert.assertTrue(count == 0);
    }

    @Test(priority = 3)
    public void updateUserTest() {

        String updatePayload = "{\n" +
                "  \"name\": \""+nameUpdated+"\",\n" +
                "  \"email\": \""+emailUpdated+"\",\n" +
                "  \"status\": \"active\"\n" +
                "}";

        Response response = UserAPI.updateUser(request, userId, updatePayload);

        // Verify the status code is 200.
        Assert.assertEquals(response.statusCode(), 200);
        // Validate the updated fields in the response body (status must be active)
        Assert.assertEquals(response.jsonPath().getString("name"), nameUpdated);
        Assert.assertEquals(response.jsonPath().getString("email"), emailUpdated);
        Assert.assertEquals(response.jsonPath().getString("status"), "active");


        // Validate the response body of GET /users?status=active to check new user match the payload
        Response activeUsers = UserAPI.getActiveUsers(request);
        List<?> users = activeUsers.as(List.class);

        boolean found = activeUsers.jsonPath()
                .getList("id")
                .contains(userId);
        Assert.assertTrue(found);
        List<String> names = activeUsers.jsonPath().getList("name");
        Assert.assertEquals(names.getFirst(),nameUpdated);

        // Compare number of user
        int count = users.size();
        System.out.println("Active users count: " + count);
        Assert.assertTrue(count == 1 );
    }

    @Test(priority = 4)
    public void deleteUserTest() {

        Response response = UserAPI.deleteUser(request, userId);
        // Verify the status code is 204.
        Assert.assertEquals(response.statusCode(), 204);

        // Attempt to fetch the user again and verify the status code is 404.
        Response getResponse = UserAPI.getUser(request, userId);
        Assert.assertEquals(getResponse.statusCode(), 404);
    }
}