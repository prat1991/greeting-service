package com.example.demo.steps

import com.microsoft.playwright.APIRequestContext
import com.microsoft.playwright.APIResponse
import com.microsoft.playwright.Playwright
import io.cucumber.java.AfterAll
import io.cucumber.java.BeforeAll
import io.cucumber.java.en.When
import io.cucumber.java.en.Then

class GreetingApiSteps {

    static Playwright playwright
    static APIRequestContext api      // an HTTP client -- NOT a browser
    APIResponse response

    static final String BASE_URL =
            System.getProperty("BASE_URL") ?: System.getenv("BASE_URL") ?: "http://localhost:8080"

    @BeforeAll
    static void openApiClient() {
        playwright = Playwright.create()
        api = playwright.request().newContext()   // no chromium().launch() here
    }

    @AfterAll
    static void closeApiClient() {
        api?.dispose()
        playwright?.close()
    }

    @When("I GET the greeting for {string}")
    void iGetTheGreetingFor(String name) {
        response = api.get(BASE_URL + "/api/greeting?name=" + name)
    }

    @Then("the response is OK")
    void theResponseIsOk() {
        assert response.ok()          // Groovy power-assert; true for a 2xx status
    }

    @Then("the JSON message is {string}")
    void theJsonMessageIs(String expected) {
        assert response.text().contains('"message":"' + expected + '"')
    }
}
