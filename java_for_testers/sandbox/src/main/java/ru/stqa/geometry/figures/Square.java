package ru.stqa.geometry.figures;

public record Square (double side) {

    public Square {
        if(side < 0) {
            throw new IllegalArgumentException("Square side should be non-negative");
        }
    }

    public double area() {
        return this.side * this.side;
    }

    public static void printArea(Square square) {
        System.out.printf("Площадь квадрата со стороной %f = %f %n", square.side, square.area());
    }

    public double perimeter() {
        return this.side * 4;
    }

    public static void printPerimeter(Square square) {
        System.out.printf("Периметр квадрата со стороной %f = %f %n", square.side, square.perimeter());
    }
}
