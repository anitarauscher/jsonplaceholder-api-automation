package org.jsonplaceholder.stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.http.ContentType;
import org.hamcrest.Matchers;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.hamcrest.MatcherAssert.assertThat;

public class PostsStepDefinitions {

    private static final String BASE_URL = "https://jsonplaceholder.typicode.com";
    private Response response;

    @Given("the API is running")
    public void the_api_is_running() {
        RestAssured.baseURI = BASE_URL;
    }

    @When("I send a GET request to {string}")
    public void i_send_a_get_request_to(String path) {
        response = RestAssured.given().when().get(path);
    }

    @When("I send a POST request to {string} with title {string} and body {string} and userId {int}")
    public void i_send_a_post_request_to_with_title_and_body_and_userId(String path, String title, String body, Integer userId) {
        Map<String, Object> bodyMap = new HashMap<>();
        bodyMap.put("title", title);
        bodyMap.put("body", body);
        bodyMap.put("userId", userId);

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(bodyMap)
                .post(path);
    }

    @When("I send a PUT request to {string} with title {string} and body {string} and userId {int}")
    public void i_send_a_put_request_to_with_title_and_body_and_userId(String path, String title, String body, Integer userId) {
        Map<String, Object> bodyMap = new HashMap<>();
        bodyMap.put("title", title);
        bodyMap.put("body", body);
        bodyMap.put("userId", userId);

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(bodyMap)
                .put(path);
    }

    @When("I send a PATCH request to {string} with title {string}")
    public void i_send_a_patch_request_to_with_title(String path, String title) {
        Map<String, Object> bodyMap = new HashMap<>();
        bodyMap.put("title", title);

        response = RestAssured.given()
                .contentType(ContentType.JSON)
                .body(bodyMap)
                .patch(path);
    }

    @When("I send a DELETE request to {string}")
    public void i_send_a_delete_request_to(String path) {
        response = RestAssured.given().delete(path);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer code) {
        assertThat("Unexpected status code", response.getStatusCode(), Matchers.equalTo(code));
    }

    @Then("the response should contain a list of posts")
    public void the_response_should_contain_a_list_of_posts() {
        List<Map<String, Object>> posts = response.jsonPath().getList("$");
        assertThat("Posts list should not be empty!", posts.size(), Matchers.greaterThan(0));
    }

    @Then("the response should contain a post with id {int}")
    public void the_response_should_contain_a_post_with_id(Integer id) {
        Integer returnedId = response.jsonPath().getInt("id");
        assertThat(returnedId, Matchers.equalTo(id));
    }

    @Then("the response should contain the new post")
    public void the_response_should_contain_the_new_post() {
        assertThat(response.jsonPath().getString("title"), Matchers.notNullValue());
        assertThat(response.jsonPath().getString("body"), Matchers.notNullValue());
        assertThat(response.jsonPath().getInt("userId"), Matchers.notNullValue());
    }

    @Then("the response should contain the updated post")
    public void the_response_should_contain_the_updated_post() {
        assertThat(response.jsonPath().getString("title"), Matchers.notNullValue());
        assertThat(response.jsonPath().getString("body"), Matchers.notNullValue());
    }

    @Then("the response should contain a post with the updated {string} value {string}")
    public void the_response_should_contain_a_post_with_the_updated_value(String key, String value) {
        assertThat(response.jsonPath().getString(key), Matchers.equalTo(value));
    }

    @Then("the response body should be empty")
    public void the_response_body_should_be_empty() {
        Map<String, Object> map = response.jsonPath().getMap("$");
        assertThat(map.size(), Matchers.equalTo(0));
    }

}