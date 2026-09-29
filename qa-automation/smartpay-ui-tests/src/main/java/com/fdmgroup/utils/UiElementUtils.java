package com.saurabh.utils;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UiElementUtils {

    // attributes
    private static final String COOKIE_CSS = String.join(",",
            "#onetrust-accept-btn-handler", ".onetrust-close-btn-handler",
            "#CybotCookiebotDialogBodyLevelButtonLevelOptinAllowAll",
            "#CybotCookiebotDialogBodyButtonAccept", ".osano-cm-accept-all",
            "button[id*='accept-all']", "button[id*='acceptAll']",
            "button[class*='accept-all']", "button[class*='acceptAll']",
            "button[aria-label*='accept' i]", "button[aria-label*='allow' i]"
    );

    private static final String XPATH_LC =
            "translate(normalize-space(.),'ABCDEFGHIJKLMNOPQRSTUVWXYZ','abcdefghijklmnopqrstuvwxyz')";

    private static final List<String> COOKIE_TEXTS = List.of(
            "accept all cookies", "accept all", "allow all cookies", "allow all",
            "accept", "i agree", "got it", "ok"
    );

    // methods
    public static void dismissUiElement(WebDriver webDriver) {
        if (tryDismiss(webDriver)) return;

        // Retry inside any visible iframes (some consent managers render there)
        for (WebElement frame : webDriver.findElements(By.tagName("iframe"))) {
            if (!frame.isDisplayed()) continue;
            try {
                webDriver.switchTo().frame(frame);
                if (tryDismiss(webDriver)) return;
            } catch (Exception ignored) {
            } finally {
                webDriver.switchTo().defaultContent(); // always restore context
            }
        }
    }

    private static boolean tryDismiss(WebDriver webDriver) {
        // Phase 1 — wait briefly for any CSS-identifiable button
        try {
            WebElement btn = new WebDriverWait(webDriver, Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(By.cssSelector(COOKIE_CSS)));
            return clickEl(btn, webDriver);
        } catch (TimeoutException ignored) {}

        // Phase 2 — text-based XPath; page has already had 3s to settle
        for (String text : COOKIE_TEXTS) {
            Optional<WebElement> match = webDriver
                    .findElements(By.xpath("//button[" + XPATH_LC + "='" + text + "']"))
                    .stream().filter(el -> el.isDisplayed() && el.isEnabled()).findFirst();
            if (match.isPresent() && clickEl(match.get(), webDriver)) return true;
        }
        return false;
    }

    private static boolean clickEl(WebElement el, WebDriver webDriver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) webDriver;
            js.executeScript("arguments[0].scrollIntoView({block:'center'});", el);
            try { el.click(); }
            catch (ElementClickInterceptedException e) { js.executeScript("arguments[0].click();", el); }
            return true;
        } catch (Exception ignored) {
            return false;
        }
    }
}
