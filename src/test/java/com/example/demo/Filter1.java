package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Filter1 {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver", "C:\\webdrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://nudeparf.ru/");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement burgerIcon =wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"nav569615933\"]/div/div[2]/div[2]/button")));
        burgerIcon.click();
        WebElement forHer = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec569615933\"]/div[4]/div/div[1]/nav/ul/li[8]/a")));
        forHer.click();
        WebElement fragranceFamily = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec595791357\"]/div[1]/div/div[1]/div/div[1]/div[3]/div[5]/div[1]")));
        fragranceFamily.click();
        WebElement aquatic = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec595791357\"]/div[1]/div/div[1]/div/div[1]/div[3]/div[5]/div[2]/div/label[1]/div")));
        aquatic.click();
        driver.quit();
    }
}
