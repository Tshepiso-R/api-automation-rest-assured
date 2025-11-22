package com.api.tests;

import com.api.models.Post;
import com.api.utils.ApiHelper;
import com.api.utils.TestDataReader;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class JsonPlaceholderApiTests extends BaseTest {
    
    private Integer createdPostId;
    
    @Test(priority = 1, description = "GET - Retrieve list of posts")
    public void testGetListPosts() {
        System.out.println("\n=== Test: GET List of Posts ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .get(TestDataReader.getPostsEndpoint())
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].id", notNullValue())
            .body("[0].title", notNullValue())
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        int totalPosts = response.jsonPath().getList("$").size();
        System.out.println("Total posts retrieved: " + totalPosts);
        System.out.println("? Test Passed: Successfully retrieved list of posts");
    }
    
    @Test(priority = 2, description = "GET - Retrieve single post")
    public void testGetSinglePost() {
        System.out.println("\n=== Test: GET Single Post ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .get(TestDataReader.getPostsEndpoint() + "/1")
        .then()
            .statusCode(200)
            .body("id", equalTo(1))
            .body("userId", notNullValue())
            .body("title", notNullValue())
            .body("body", notNullValue())
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        String title = response.jsonPath().getString("title");
        System.out.println("Post title: " + title);
        System.out.println("? Test Passed: Successfully retrieved single post");
    }
    
    @Test(priority = 3, description = "POST - Create new post")
    public void testCreatePost() {
        System.out.println("\n=== Test: POST Create New Post ===");
        
        Post post = new Post(
            TestDataReader.getPostTitle(),
            TestDataReader.getPostBody(),
            Integer.parseInt(TestDataReader.getPostUserId())
        );
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
            .body(post)
        .when()
            .post(TestDataReader.getPostsEndpoint())
        .then()
            .statusCode(201)
            .body("title", equalTo(TestDataReader.getPostTitle()))
            .body("body", equalTo(TestDataReader.getPostBody()))
            .body("id", notNullValue())
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        createdPostId = response.jsonPath().getInt("id");
        
        Assert.assertNotNull(createdPostId, "Post ID should not be null");
        System.out.println("? Test Passed: Post created successfully - ID: " + createdPostId);
    }
    
    @Test(priority = 4, description = "PUT - Update post")
    public void testUpdatePost() {
        System.out.println("\n=== Test: PUT Update Post ===");
        
        Post updatedPost = new Post(
            TestDataReader.getUpdateTitle(),
            TestDataReader.getUpdateBody(),
            1
        );
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
            .body(updatedPost)
        .when()
            .put(TestDataReader.getPostsEndpoint() + "/1")
        .then()
            .statusCode(200)
            .body("title", equalTo(TestDataReader.getUpdateTitle()))
            .body("body", equalTo(TestDataReader.getUpdateBody()))
            .body("id", equalTo(1))
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        System.out.println("? Test Passed: Post updated successfully");
    }
    
    @Test(priority = 5, description = "PATCH - Partially update post")
    public void testPartialUpdatePost() {
        System.out.println("\n=== Test: PATCH Partial Update ===");
        
        String requestBody = "{\"title\": \"Patched Title\"}";
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
            .body(requestBody)
        .when()
            .patch(TestDataReader.getPostsEndpoint() + "/1")
        .then()
            .statusCode(200)
            .body("title", equalTo("Patched Title"))
            .body("id", equalTo(1))
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        System.out.println("? Test Passed: Post partially updated successfully");
    }
    
    @Test(priority = 6, description = "DELETE - Delete post")
    public void testDeletePost() {
        System.out.println("\n=== Test: DELETE Post ===");
        
        given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .delete(TestDataReader.getPostsEndpoint() + "/1")
        .then()
            .statusCode(200);
        
        System.out.println("Status Code: 200");
        System.out.println("? Test Passed: Post deleted successfully");
    }
    
    @Test(priority = 7, description = "GET - Retrieve users")
    public void testGetUsers() {
        System.out.println("\n=== Test: GET Users ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .get(TestDataReader.getUsersEndpoint())
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].name", notNullValue())
            .body("[0].email", notNullValue())
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        System.out.println("? Test Passed: Successfully retrieved users");
    }
    
    @Test(priority = 8, description = "GET - Filter posts by userId")
    public void testFilterPostsByUserId() {
        System.out.println("\n=== Test: GET Posts Filtered by UserId ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
            .queryParam("userId", 1)
        .when()
            .get(TestDataReader.getPostsEndpoint())
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].userId", equalTo(1))
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        System.out.println("? Test Passed: Posts filtered by userId successfully");
    }
    
    @Test(priority = 9, description = "GET - Nested resource (post comments)")
    public void testGetPostComments() {
        System.out.println("\n=== Test: GET Post Comments (Nested Resource) ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .get(TestDataReader.getPostsEndpoint() + "/1/comments")
        .then()
            .statusCode(200)
            .body("$", not(empty()))
            .body("[0].postId", equalTo(1))
            .body("[0].email", notNullValue())
            .extract().response();
        
        ApiHelper.logResponse(response);
        
        System.out.println("? Test Passed: Successfully retrieved post comments");
    }
    
    @Test(priority = 10, description = "Verify response time is acceptable")
    public void testResponseTime() {
        System.out.println("\n=== Test: Response Time Check ===");
        
        Response response = given()
            .spec(ApiHelper.getRequestSpec())
            .baseUri(TestDataReader.getBaseUrl())
        .when()
            .get(TestDataReader.getPostsEndpoint())
        .then()
            .statusCode(200)
            .time(lessThan(3000L))
            .extract().response();
        
        long responseTime = response.getTime();
        System.out.println("Response Time: " + responseTime + "ms");
        System.out.println("? Test Passed: Response time is under 3 seconds");
    }
}
