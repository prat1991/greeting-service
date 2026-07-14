package com.example.demo

import com.microsoft.playwright.BrowserType
import com.microsoft.playwright.Playwright

class PlaywrightDemo {
    static void main(String[] args) {
        Playwright.create().withCloseable { pw ->     // Groovy's try-with-resources
            def browser = pw.chromium().launch(
                new BrowserType.LaunchOptions()
                    .setHeadless(false)               // show the window...
                    .setSlowMo(1000))                 // ...and pause 1s between actions

            def page = browser.newPage()
            page.navigate("http://localhost:8081")    // the running service

            page.locator("#name").fill("Ada")         // a Locator = a lazy handle to an element
            page.locator("#greet-btn").click()        // Playwright auto-waits before clicking

            println "Page shows: " + page.locator("#greeting").textContent()
            browser.close()
        }
    }
}
