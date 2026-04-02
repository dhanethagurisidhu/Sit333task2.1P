package sit707_week2;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import org.apache.commons.io.FileUtils;
import io.github.bonigarcia.wdm.WebDriverManager;

public class SeleniumOperations {

    // Sleep method
    public static void sleep(int sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // ===== Parabank Registration =====
    public static void parabank_registration_page(String url) {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        driver.manage().window().maximize();
        driver.get(url);

        sleep(2);

        try {
            // Personal Info
            driver.findElement(By.id("customer.firstName")).sendKeys("Gursharanpreet Singh");
            driver.findElement(By.id("customer.lastName")).sendKeys("Sidhu");
            driver.findElement(By.id("customer.address.street")).sendKeys("Monvida Streer ");
            driver.findElement(By.id("customer.address.city")).sendKeys("Melbourne");
            driver.findElement(By.id("customer.address.state")).sendKeys("VIC");
            driver.findElement(By.id("customer.address.zipCode")).sendKeys("3750");
            driver.findElement(By.id("customer.phoneNumber")).sendKeys("0411647700");
            driver.findElement(By.id("customer.ssn")).sendKeys("77007700");

            // Account Info
            driver.findElement(By.id("customer.username"))
                  .sendKeys("user" + System.currentTimeMillis());

            driver.findElement(By.id("customer.password")).sendKeys("Gurisingh");
            driver.findElement(By.id("repeatedPassword")).sendKeys("Gurisingh");

            sleep(2);

            // Submit
            driver.findElement(By.xpath("//input[@value='Register']")).click();

            sleep(3);

            // Screenshot
            File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            FileUtils.copyFile(src, new File("parabank_screenshot.png"));

            System.out.println("Parabank screenshot saved!");

        } catch (IOException e) {
            e.printStackTrace();
        }

        sleep(2);

        driver.quit();
    }
}