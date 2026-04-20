package org.example;

import lombok.*;

@Getter
@NoArgsConstructor

public class Circle {

    private static final double PI = Math.PI;
    public static final double MAX_RADIUS = Math.sqrt(Double.MAX_VALUE / Math.PI) * 0.99999;
    private double radius;

    public Circle(double radius) {
        setRadius(radius);
    }

    public void setRadius(double radius) {
        if (radius < 0) {
            throw new IllegalArgumentException("Радиус не может быть отрицательным");
        }
        if (radius > MAX_RADIUS) {
            throw new ArithmeticException("Радиус превышает допустимый диапазон для результата (типа double)");
        }
        this.radius = radius;
    }


    public static double getArea(double radius) {

        if (radius < 0) {
            throw new IllegalArgumentException("Радиус не может быть отрицательным");
        }
        if (radius > MAX_RADIUS) {
            throw new ArithmeticException("Радиус превышает допустимый диапазон для результата (типа double)");
        }

        double circleArea = PI * radius * radius;
        double roundedCircleArea = Math.round(circleArea * 1e5) / 1e5; // округление до 5 знаков после запятой
        return roundedCircleArea;
}

    @Override
    public String toString() {
        return "Круг с радиусом: " + radius + " см. " + "будет иметь площадь " + getArea(radius) + " см.";
    }
}
