Feature: Posts endpoint

  Scenario: Retrieve all posts
    Given the API is running
    When I send a GET request to "/posts"
    Then the response status code should be 200
    And the response should contain a list of posts

  Scenario: Retrieve a single post by ID
    Given the API is running
    When I send a GET request to "/posts/1"
    Then the response status code should be 200
    And the response should contain a post with id 1

  Scenario: Create a new post
    Given the API is running
    When I send a POST request to "/posts" with title "foo" and body "bar" and userId 1
    Then the response status code should be 201
    And the response should contain the new post

  Scenario: Update a post
    Given the API is running
    When I send a PUT request to "/posts/1" with title "updated title" and body "updated body" and userId 1
    Then the response status code should be 200
    And the response should contain the updated post

  Scenario: Patch a post (partial update)
    Given the API is running
    When I send a PATCH request to "/posts/1" with title "Patched Title"
    Then the response status code should be 200
    And the response should contain a post with the updated "title" value "Patched Title"

  Scenario: Delete a post
    Given the API is running
    When I send a DELETE request to "/posts/1"
    Then the response status code should be 200
    And the response body should be empty