import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;

public class Zadatak3 {
    public static void main(String[] args) throws InterruptedException {

        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.navigate().to("https://bing.com");
        Thread.sleep(2000);

        WebElement bingSearch = driver.findElement(By.id("sb_form_q"));
        bingSearch.clear();
        bingSearch.sendKeys("Wikipedia");
        bingSearch.sendKeys(Keys.ENTER);
        Thread.sleep(2000);

        WebElement wikipediaLink = driver.findElement(By.linkText("Wikipedia"));
        wikipediaLink.click();
        Thread.sleep(2000);

        ArrayList<String> listaTabova = new ArrayList<>(driver.getWindowHandles());
        driver.switchTo().window(listaTabova.get(1));
        Thread.sleep(2000);

        WebElement wikipediaSearch = driver.findElement(By.name("search"));
        wikipediaSearch.clear();
        wikipediaSearch.sendKeys("Nikola Tesla");
        wikipediaSearch.sendKeys(Keys.ENTER);
        Thread.sleep(3000);

        driver.quit();
    }
}
