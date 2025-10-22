package com.example.demo;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

    public class Search1 {
        public static void main(String[] args) {
            System.setProperty("webdriver.chrome.driver", "C:\\w\\chromedriver.exe");
            WebDriver driver = new ChromeDriver();
                driver.manage().window().maximize();
                driver.get("https://nudeparf.ru/");
                WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
                WebElement searchIcon = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#nav569615933 > div > div.t451__menu__content > div.t451__rightside.t451__side.t451__side_socials > div.t-menuwidgeticons__wrapper > div.t-menuwidgeticons__icon.t-menuwidgeticons__search.t-menuwidgeticons__icon_lg > a > svg")));
                searchIcon.click();
                WebElement searchInput = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#rec574581932 > div > div > div > div > div.t-search-widget__inputcontainer.t-col.t-col_8.t-prefix_2 > div > input")));searchInput.sendKeys("tom ford");
                WebElement perfumeItems = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"rec574581932\"]/div/div/div[2]/div")));
                String text = perfumeItems.getText();
                assertThat(text).contains("tom ford");
            driver.quit();
           }
        }


