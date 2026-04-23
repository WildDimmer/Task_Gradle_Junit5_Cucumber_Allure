package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.ru.Дано;
import io.cucumber.java.ru.Когда;
import io.cucumber.java.ru.Тогда;
import org.example.Circle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CircleSteps {

    private double radius;
    private double result;
    private Exception exception;

    @Дано("Пользователь вводит радиус, равный {double}")
    public void пользовательВводитРадиусРавныйРадиус(double radius) {
        this.radius = radius;
        System.out.println("Радиус: " + radius);
    }

    @Когда("программа высчитывает площадь круга")
    public void программаВычисляетПлощадьКруга() {
        result = Circle.getArea(radius);
        System.out.println("Площадь: " + result);
    }

    @Тогда("Результат должен быть {double}")
    public void результатДолженБытьОжидаемый(double expected) {
        assertEquals(expected, result, 0.0001);
        System.out.println("Ожидалось: " + expected);
    }

    @Дано("Пользователь вводит недопустимое значение {double}")
    public void пользовательВводитНедопустимоеЗначениеРадиус(double radius) {
        this.radius = radius;
    }

    @Когда("программа пытается высчитать площадь круга")
    public void программаПытаетсяВысчитатьПлощадьКруга() {
        try {
            result = Circle.getArea(radius);
            exception = null;
        } catch (Exception e) {
            exception = e;
        }
    }

    @Тогда("Должна быть выведена ошибка {string}")
    public void должнаБытьВыведенаОшибкаСообщение(String expectedMessage) {
        assertNotNull(exception);
        assertEquals(expectedMessage, exception.getMessage());
    }





}