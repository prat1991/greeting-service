package com.example.demo.steps

import com.microsoft.playwright.Browser
import com.microsoft.playwright.Page
import com.microsoft.playwright.Playwright
import io.cucumber.java.AfterAll
import io.cucumber.java.BeforeAll
import io.cucumber.java.After
import io.cucumber.java.Before
import io.cucumber.java.en.Given
import io.cucumber.java.en.When
import io.cucumber.java.en.Then

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat

class GreetingSteps {

    static Playwright playwright        // shared: starting a browser is expensive
    static Browser browser
    Page page                           // fresh per scenario

    static final String BASE_URL =
            System.getProperty("BASE_URL") ?: System.getenv("BASE_URL") ?: "http://localhost:8080"

    @BeforeAll
    static void launchBrowser() {
        playwright = Playwright.create()
        browser = playwright.chromium().launch()      // headless now (fast, for CI)
    }

    @AfterAll
    static void closeBrowser() {
        browser?.close()
        playwright?.close()
    }

    @Before
    void openIsolatedPage() {
        page = browser.newContext().newPage()         // clean session each scenario
    }

    @After
    void closePage() {
        page?.context()?.close()
    }

    @Given("I open the greeting page")
    void iOpenTheGreetingPage() {
        page.navigate(BASE_URL)
    }

    @When("I enter the name {string}")
    void iEnterTheName(String name) {                 // {string} -> this argument
        page.locator("#name").fill(name)
    }

    @When("I click the greet button")
    void iClickTheGreetButton() {
        page.locator("#greet-btn").click()
    }

    @Then("I should see the greeting {string}")
    void iShouldSeeTheGreeting(String expected) {
        assertThat(page.locator("#greeting")).hasText(expected)   // retries until it matches
    }
}
