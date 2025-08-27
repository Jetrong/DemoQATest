package guru.qa;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.*;


public class DemoQATest {

    @BeforeAll
    static void beforeAll(){
        Configuration.startMaximized = true;
    }

    @Test
    void fillFormTest(){
        open("https://demoqa.com/automation-practice-form");
        $("#firstName").setValue("Roma");
        $("#lastName").setValue("Anisimov");
        $("#userEmail").setValue("romaAA@mail.ru");
        $(".custom-control-label").click();
        $("#userNumber").setValue("89172228997");
        $(".react-datepicker__input-container input").click();
        $(".react-datepicker__month-select").selectOptionByValue("6");
        $(".react-datepicker__year-select").selectOptionByValue("2000");
        $(".react-datepicker__day--021:not(.react-datepicker__day--outside-month)").click();
        $("label[for='hobbies-checkbox-1']").click();
        $("label[for='hobbies-checkbox-2']").click();
        $("label[for='hobbies-checkbox-3']").click();
        $("#currentAddress").setValue("adress 1");
        $("#state").click();
        $(byText("Uttar Pradesh")).click();
        $("#city").click();
        $(byText("Lucknow")).click();
        $("#submit").click();

        $(".table-responsive").shouldHave(text("Roma Anisimov"));
        $(".table-responsive").shouldHave(text("romaAA@mail.ru"));
        $(".table-responsive").shouldHave(text("Male"));
        $(".table-responsive").shouldHave(text("8917222899"));
        $(".table-responsive").shouldHave(text("21 July,2000"));
        $(".table-responsive").shouldHave(text("Sports, Reading, Music"));
        $(".table-responsive").shouldHave(text("adress 1"));
        $(".table-responsive").shouldHave(text("Uttar Pradesh Lucknow"));




    }
}
