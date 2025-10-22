package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class AddToCart1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\w\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://nudeparf.ru/");
            WebElement bestsellers = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec596226760\"]/div/div/div[14]/a/img")));
            bestsellers.click();
            WebElement perfumeItem = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec596484392\"]/div[1]/div/div[3]/div[1]/a/div[2]/div[1]")));
            perfumeItem.click();
            WebElement addToCart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec596484392\"]/div[1]/div/div[5]/div[2]/div/div/div/div[1]/div[2]/div[5]/a[1]")));
            addToCart.click();
            WebElement cartMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("t706__cartwin-content")));
            String messageText = cartMessage.getText();
            assertThat(messageText).doesNotContain("Shopping cart is empty. Add at least one product");
            driver.quit();
    }
}

