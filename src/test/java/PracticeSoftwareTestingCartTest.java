import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class PracticeSoftwareTestingCartTest {

    @Test
    public void testTimKiemVaThemVaoGioHang() throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();

      //Tìm sp
        driver.get("https://practicesoftwaretesting.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("search-query"))).sendKeys("hammer");
        driver.findElement(By.cssSelector("[data-test='search-submit']")).click();
        Thread.sleep(4500);


        wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[data-test='search_completed'] a.card"))).click();
        Thread.sleep(1500);

        WebElement oSoLuong = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("quantity-input")));
        oSoLuong.clear();
        oSoLuong.sendKeys("2");
        Thread.sleep(1000);

        wait.until(ExpectedConditions.elementToBeClickable(By.id("btn-add-to-cart"))).click();
        Thread.sleep(2000);

        WebElement gioHangCount = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("lblCartCount")));
        assertEquals("2", gioHangCount.getText().trim());

        driver.quit();
    }
}
