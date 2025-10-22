package com.example.demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddAndRemoveFromFavourites1 {
        public static void main(String[] args) {
            System.setProperty("webdriver.chrome.driver", "C:\\w\\chromedriver.exe");
            WebDriver driver = new ChromeDriver();
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            driver.get("https://nudeparf.ru/");
            WebElement burgerIcon =wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#nav569615933 > div > div.t451__menu__content > div.t451__leftside.t451__side.t451__side_burger > button")));
            burgerIcon.click();
            WebElement catalog = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#rec569615933 > div.t451.t451m.t451m__left.t451m__menu_show > div > div.t451m__top > nav > ul > li:nth-child(2) > a")));
            catalog.click();
            WebElement addToFavourites = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#rec568412239 > div.t951 > div > div.js-store-cont-w-filter.t951__cont-w-filter.t-store__grid-cont.t-store__grid-cont_col-width_stretch.t-container > div.t951__cont-wrapper > div.t951__grid-cont.js-store-grid-cont.t-store__grid-cont_col-width_stretch.t-container.t-store__grid-cont_mobile-grid.t-store__mobile-two-columns.mobile-two-columns.t951__container_mobile-grid.t-store__valign-buttons > div:nth-child(8) > a > div.t-store__card__imgwrapper.t-store__card__imgwrapper_original-ratio.t-store__card__imgwrapper_3-4.t1002__picture-wrapper > a")));
            addToFavourites.click();
            WebElement favourites = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#nav569615933 > div > div.t451__menu__content > div.t451__rightside.t451__side.t451__side_socials > div.t-menuwidgeticons__wrapper > div.t-menuwidgeticons__icon.t-menuwidgeticons__wishlist.t-menuwidgeticons__icon_lg > a > svg")));
            favourites.click();
            WebElement deleteItem = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"rec602018829\"]/div/div[2]/div/div[3]/div/div[4]/img")));
            deleteItem.click();
            driver.quit();
        }
    }

