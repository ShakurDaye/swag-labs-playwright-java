package tests;

import com.microsoft.playwright.Locator;
import org.junit.jupiter.api.Test;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class LoginTests extends BaseTest {
    @Test
    void validSuccessfulLogin(){
        page.navigate("https://www.saucedemo.com/");
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("secret_sauce");
        page.locator("#login-button").click();

        assertThat(page).hasURL("https://www.saucedemo.com/inventory.html");
        assertThat(page.locator(".title")).hasText("Products");
    }
    @Test
    void invalidPassword(){
        page.navigate("https://www.saucedemo.com/");
        page.locator("#user-name").fill("standard_user");
        page.locator("#password").fill("bat_man");
        page.locator("#login-button").click();

        // Locate error message
        Locator errorMessage = page.locator("[data-test='error']");

        // Assert error message is visible
        assertTrue(errorMessage.isVisible(), "Error Message should be displayed");

        //Assert Error Message Text
        assertEquals(
                "Epic sadface: Username and password do not match any user in this service",
                errorMessage.textContent().trim()
        );
    }
}

