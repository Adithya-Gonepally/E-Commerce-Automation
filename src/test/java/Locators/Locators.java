package Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;
import java.util.Set;

public class Locators {
    // Shared static variables used across methods
    static WebDriver driver;
    static WebElement element;
    static String parentHandle;
    static List<WebElement> prices;
    static int value;

    // Locate the search input box where user types queries
    public static WebElement inputBox(WebDriver driver) {
        element = driver.findElement(By.className("lNPl8b"));
        return element;
    }

    // Locate the search button to trigger the search action
    public static WebElement Search(WebDriver driver){
        element = driver.findElement(By.className("kV1UjG"));
        return element;
    }

    // Locate the first product/item in the search results
    public static WebElement firstItem(WebDriver driver) {
        element= driver.findElement(By.xpath("(//a[@class='pIpigb'])[1]"));
        return element;
    }

    // Locate the second product/item in the search results
    public static WebElement secondItem(WebDriver driver) {
        element = driver.findElement(By.xpath("(//a[@class='pIpigb'])[3]"));
        return element;
    }

    // Switch focus from parent window to child window (e.g., product detail page opened in new tab)
    public static void switchingToChildHanle(WebDriver driver){
        parentHandle = driver.getWindowHandle();
        String childHandle = null;
        Set<String> winHandles = driver.getWindowHandles();
        for(String s: winHandles){
            if(!s.equals(parentHandle))
                childHandle = s;
        }
        driver.switchTo().window(childHandle);
    }

    // Switch focus back to parent window
    public static void switchingToParentHandle(WebDriver driver){
        driver.switchTo().window(parentHandle);
    }

    // Wait until "Add to Cart" button is clickable, then return it
    public static WebElement addToCart(WebDriver driver){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        return wait.until(ExpectedConditions.elementToBeClickable(By.className("IUmgrZ")));
    }

    // Utility method to clean currency strings like "₹1,234"
    public static int cleanCurrency(String text) {
        String cleaned = text.replace("₹", "").replace(",", "").trim();
        return Integer.parseInt(cleaned);
    }

    // Collect all product prices, clean the text (remove ₹ and commas), convert to integer and sum them
    public static int Prices(WebDriver driver) {
        prices = driver.findElements(By.className("Mmn1B1"));
        int sum = 0;
        for (WebElement price : prices) {
            value = cleanCurrency(price.getText());
            sum += value;
        }
        return sum;
    }

    // Retrieve GST amount from checkout summary, clean it and convert to integer
    public static int gst(WebDriver driver){
        element = driver.findElement(By.xpath("(//span[@class='qCly9Z'])[3]"));
        value = cleanCurrency(element.getText());
        return value;
    }

    // Retrieve total payable amount from checkout summary, clean it and convert to integer
    public static int totalAmount(WebDriver driver){
        element = driver.findElement(By.xpath("(//div[@class='oyozru']/span)[2]"));
        value = cleanCurrency(element.getText());
        return value;
    }

    // Validate if (sum of product prices + GST) equals the displayed total amount
    // Useful for verifying correctness of e-commerce calculations
    public static void amountValidation(WebDriver driver){
        if(Locators.Prices(driver) + Locators.gst(driver) == Locators.totalAmount(driver)){
            System.out.println("Retrieved amount matches");
        }
        else{
            System.out.println("Retrieved amount does not match");
        }
    }
}
