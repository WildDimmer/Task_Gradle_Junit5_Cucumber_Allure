package org.example;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class CircleAreaTest {

        @Test
        void checkRadiusZero() {
            assertEquals(0.0, Circle.getArea(0.0), 0.001);
        }

        @Test
        void checkMinValueRadius() {
            assertEquals(0.0, Circle.getArea(Double.MIN_VALUE), 0.001);
        }

        @Test
        void checkRadiusNegativeValue() {
            assertThrows(IllegalArgumentException.class, () -> new Circle(-0.1));
        }

        @Test
        void checkMaxRadiusToAreaOverflow() {
            double maxRadius = Circle.MAX_RADIUS * 1.1;
            assertThrows(ArithmeticException.class, () -> new Circle(maxRadius));
        }

        @ParameterizedTest
        @ValueSource(doubles = {1.0, 2.5, 10.0})
        void checkValidPositiveRadius(double radius) {
            double expected = Math.PI * radius * radius;
            assertEquals(expected, Circle.getArea(radius), 0.001);
        }
    }
