package com.scraper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class SenateScraper {

    private static final String URL = "https://akleg.gov/senate.php";
    private static final String JSON_FILE_PATH = "senators.json";

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--disable-gpu", "--no-sandbox", "--window-size=1920,1080");

        WebDriver driver = new ChromeDriver(options);

        try {
            driver.get(URL);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            WebElement rosterContainer = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(By.cssSelector("ul.people-list"))
            );

            List<WebElement> memberBlocks = rosterContainer.findElements(By.tagName("li"));
            System.out.println("Page title: " + driver.getTitle());
            System.out.println("Page source length: " + driver.getPageSource().length());
            System.out.println("Found " + memberBlocks.size() + " member blocks");

            List<Senator> senators = new ArrayList<>();

            for (WebElement block : memberBlocks) {
                try {
                    String name = getTextSafe(block, By.cssSelector("h3.name"));
                    String position = getTextSafe(block, By.cssSelector("div.district"));
                    String party = getTextSafe(block, By.cssSelector("div.party"));
                    String address = getTextSafe(block, By.cssSelector("div.address"));
                    String phone = getTextSafe(block, By.cssSelector("div.phone"));
                    String email = "";
                    String profileUrl = "";

                    try {
                        WebElement emailElement = block.findElement(By.cssSelector("a[href^='mailto:']"));
                        email = emailElement.getAttribute("href").replace("mailto:", "").trim();
                    } catch (NoSuchElementException ignored) {}

                    try {
                        WebElement urlElement = block.findElement(By.cssSelector("a[href*='senator.php']"));
                        profileUrl = urlElement.getAttribute("href").trim();
                    } catch (NoSuchElementException ignored) {}

                    String title = "Senator";

                    Senator senator = new Senator(
                            name, title, position, party, address, phone, email, profileUrl
                    );
                    senators.add(senator);

                } catch (Exception ex) {
                    System.err.println("Skipping one block due to error: " + ex.getMessage());
                }
            }

            ObjectMapper mapper = new ObjectMapper();
            mapper.enable(SerializationFeature.INDENT_OUTPUT);
            mapper.writeValue(new File(JSON_FILE_PATH), senators);

            System.out.println("Data successfully scraped and saved to " + JSON_FILE_PATH);
            System.out.println("Total senators saved: " + senators.size());

        } catch (Exception e) {
            System.err.println("An error occurred during scraping: " + e.getMessage());
            e.printStackTrace();
        } finally {
            driver.quit();
            long endTime = System.currentTimeMillis();
            System.out.println("⏱ Duration: " + (endTime - startTime) / 1000.0 + " seconds");
        }
    }

    private static String getTextSafe(WebElement parent, By locator) {
        try {
            return parent.findElement(locator).getText().trim();
        } catch (NoSuchElementException e) {
            return "";
        }
    }
}


