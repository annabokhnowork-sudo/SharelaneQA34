import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ZipCodeTest {

    /*
    Прекондишн: открыть браузер
    1.открыть страницу https://sharelane.com/cgi-bin/register.py
    2.ввести в поле  Zip Code значение 12345
    3.нажать кнопку Continue
    Ожидаемый результат: мы оказались на странице с формой регистрации

    Посткондишн:закрыть браузер

    By.cssSelector("[]");
     */

    @Test
    public void checkZipCodeFieldWithFiveDigits() {
        //инициализируем браузер как Хром
        WebDriver  browser = new ChromeDriver();
        //определяем время ожидания элемента
        browser.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        browser.get("https://sharelane.com/cgi-bin/register.py");
        browser.findElement(By.name("zip_code")).sendKeys("12345");
        browser.findElement(By.cssSelector("[value=Continue]")).click();

        //создаем boolean переменную
        boolean isDisplayed = browser.findElement(By.cssSelector("[value=Register]")).isDisplayed();
        Assert.assertTrue(isDisplayed);

        browser.close();
    }

    @Test
    public void checkZipCodeFieldWithFourDigits() {
        WebDriver  browser = new ChromeDriver();
        browser.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        browser.get("https://sharelane.com/cgi-bin/register.py");
        browser.findElement(By.name("zip_code")).sendKeys("1234");
        browser.findElement(By.cssSelector("[value=Continue]")).click();
        String errorText = browser.findElement(By.xpath("//*[contains(text(),'ZIP code')]")).getText();
        Assert.assertEquals(errorText, "Oops, error on page. ZIP code should have 5 digits");
        browser.close();
    }

    @Test
    public void checkRegisterFormWithValidData() {
        WebDriver  browser = new ChromeDriver();
        browser.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        browser.get("https://sharelane.com/cgi-bin/register.py?page=1&zip_code=12345");
        browser.findElement(By.name("first_name")).sendKeys("Hanna");
        browser.findElement(By.name("last_name")).sendKeys("Liasota");
        browser.findElement(By.name("email")).sendKeys("hannaliasota@mail.ru");
        browser.findElement(By.name("password1")).sendKeys("654321");
        browser.findElement(By.name("password2")).sendKeys("654321");
        browser.findElement(By.cssSelector("[value=Register]")).click();

        String validText = browser.findElement(By.xpath("//*[contains(text(),'Account is created!')]")).getText();
        Assert.assertEquals(validText, "Account is created!");

        browser.close();
    }
}
