import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.byValue;
import static com.codeborne.selenide.Selenide.*;

public class SearchWikiTest {

    @BeforeAll
    static void beforeAll() {
        Configuration.browserSize = "1920x1080";
        Configuration.baseUrl = "https://github.com";
        Configuration.pageLoadStrategy = "eager";
    }

    // Добавь очистку перед тестом
    @BeforeEach
    public void setUp() {
        open("/selenide/selenide");
        clearBrowserCookies();
        clearBrowserLocalStorage();
    }

    @Test
        void sucessesfulTest() {
        $(byText("Wiki")).shouldBe(visible).click();
        $(byText("Show 3 more pages…")).scrollTo().shouldBe(visible).click();
        $(byText("SoftAssertions")).scrollTo().shouldBe(visible).click();
        $(byText("3. Using JUnit5 extend test class:")).scrollTo().shouldBe(visible);
    }
}