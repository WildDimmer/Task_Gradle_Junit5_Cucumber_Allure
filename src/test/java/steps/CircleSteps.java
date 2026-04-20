package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.Circle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CircleSteps {

    private double radius;
    private double result;
    private Exception exception;

    @Given("Пользователь вводит радиус, равный {double}")
    public void userEntersRadius(double radius) {
        this.radius = radius;
        System.out.println("Радиус: " + radius);
    }

    @When("программа высчитывает площадь круга")
    public void calculateArea() {
        result = Circle.getArea(radius);
        System.out.println("Площадь: " + result);
    }

    @Then("Результат должен быть {double}")
    public void resultShouldBe(double expected) {
        assertEquals(expected, result, 0.0001);
        System.out.println("Ожидалось: " + expected);
    }

    @Given("Пользователь вводит недопустимое значение {double}")
    public void userEntersInvalidRadius(double radius) {
        this.radius = radius;
    }

    @When("программа пытается высчитать площадь круга")
    public void programAttemptsToCalculateArea() {
        try {
            result = Circle.getArea(radius);
            exception = null;
        } catch (Exception e) {
            exception = e;
        }
    }

    @Then("Должна быть выведена ошибка {string}")
    public void errorShouldBeDisplayed(String expectedMessage) {
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }


}