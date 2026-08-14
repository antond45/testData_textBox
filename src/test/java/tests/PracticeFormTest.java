package tests;
import static com.codeborne.selenide.Selenide.executeJavaScript;

import org.junit.jupiter.api.*;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.*;
import static testdata.TestData.*;
public class PracticeFormTest extends TestBase{

    @Test
    void practiceFormTest() {
        open("/automation-practice-form");

        $("#submit").scrollTo();//скрол до футера

        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#userEmail").setValue(email);
        $("#genterWrapper").$(byText(gender)).click();
        $("#userNumber").setValue(phone);
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(brthMonth);
        $(".react-datepicker__year-select").selectOption(birthYear);
        $(".react-datepicker__month").$(byText(birthDay)).click();
        $("#hobbiesWrapper").$(byText(hobby)).click();
        $("#subjectsInput").setValue(subject).pressEnter();
        $("#uploadPicture").uploadFromClasspath(picture);
        $("#currentAddress").setValue(address);
        $("#state").click();
        $("#stateCity-wrapper").$(byText(state)).click();
        $("#city").click();
        $("#stateCity-wrapper").$(byText(city)).click();

        $("#submit").click();

        //form-reg
        $(".table-responsive")
                .shouldHave(text(firstName + " "+lastName))
                .shouldHave(text(email))
                .shouldHave(text(gender))
                .shouldHave(text(phone))
                .shouldHave(text(birthDay + " " + brthMonth + "," + birthYear))
                .shouldHave(text(subject))
                .shouldHave(text(hobby))
                .shouldHave(text(picture))
                .shouldHave(text(address))
                .shouldHave(text(state + " " +city));
    }

    @Test
    void onlyRequiredFieldsFillTest() {
        open("/automation-practice-form");

        $("#firstName").setValue(firstName);
        $("#lastName").setValue(lastName);
        $("#genterWrapper").$(byText(gender)).click();
        $("#userNumber").setValue(phone);
        $("#dateOfBirthInput").click();
        $(".react-datepicker__month-select").selectOption(brthMonth);
        $(".react-datepicker__year-select").selectOption(birthYear);
        $(".react-datepicker__month").$(byText(birthDay)).click();
        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $(".table-responsive")
                .shouldHave(text(firstName + " " + lastName))
                .shouldHave(text(gender))
                .shouldHave(text(phone))
                .shouldHave(text(birthDay + " " + brthMonth + "," + birthYear));
    }

    @Test
    void firstNameValidationTest() {

        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#firstName").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }

    @Test
    void lastNameValidationTest() {
        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#lastName").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }

    @Test
    void userNumberValidationTest() {
        open("/automation-practice-form");

        $("#submit").scrollIntoView(true);
        executeJavaScript("arguments[0].click();", $("#submit"));

        $("#userNumber").shouldHave(cssValue("border-color", "rgb(220, 53, 69)"));
    }

}
