package tests;

import pages.LoginPage;
import io.qameta.allure.*;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

@TestInstance(TestInstance.Lifecycle.PER_METHOD)
public class LoginTests {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().clearDriverCache().setup();
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        loginPage = new LoginPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @Epic("Login Functionality")
    @Story("Successful login")
    @Description("Проверка успешного входа с корректными данными")
    public void testSuccessfulLogin() {
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        Assertions.assertTrue(loginPage.isPageLoaded(), "Страница не загрузилась, логин не успешен");
    }

    @Test
    @Epic("Login Functionality")
    @Story("Login with invalid password")
    @Description("Проверка сообщения об ошибке при вводе неправильного пароля")
    public void testInvalidPassword() {
        loginPage.open();
        loginPage.login("standard_user", "wrong_password");
        Assertions.assertTrue(loginPage.getErrorMessage().contains("Username and password do not match"), "Ошибка не показывается или неверная");
    }

    @Test
    @Epic("Login Functionality")
    @Story("Blocked user login")
    @Description("Проверка сообщения при входе заблокированного пользователя")
    public void testBlockedUser() {
        loginPage.open();
        loginPage.login("locked_out_user", "secret_sauce");
        Assertions.assertTrue(loginPage.getErrorMessage().contains("Sorry, this user has been locked out."), "Сообщение о блокировке не отображается");
    }

    @Test
    @Epic("Login Functionality")
    @Story("Login with empty fields")
    @Description("Проверка поведения при пустых полях")
    public void testEmptyFields() {
        loginPage.open();
        loginPage.login("", "");
        Assertions.assertTrue(loginPage.getErrorMessage().contains("Epic sadface"), "Сообщение об ошибке отсутствует");
    }

    @Test
    @Epic("Login Functionality")
    @Story("Performance user login")
    @Description("Проверка входа пользователя performance_glitch_user с учетом задержек")
    public void testPerformanceGlitchUser() {
        loginPage.open();
        loginPage.login("performance_glitch_user", "secret_sauce");
        // Можно добавить ожидание или проверку, что страница загрузилась
        Assertions.assertTrue(loginPage.isPageLoaded(), "Страница не загрузилась, есть задержки");
    }
}