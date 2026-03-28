package com.src.api;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class UserAPI {

    public static Response getUser(RequestSpecification request, int id) {
        return request.get("/users/" + id);
    }

    public static Response getActiveUsers(RequestSpecification request) {
        return request.get("/users?status=active");
    }

    public static Response createUser(RequestSpecification request, String payload) {
        return request.body(payload).post("/users");
    }

    public static Response updateUser(RequestSpecification request, int id, String payload) {
        return request.body(payload).put("/users/" + id);
    }

    public static Response deleteUser(RequestSpecification request, int id) {
        return request.delete("/users/" + id);
    }
}