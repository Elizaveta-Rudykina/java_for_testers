package ru.stqa.testqa.geometry;

import ru.stqa.geometry.figures.Square;

import java.util.Random;
import java.util.function.Supplier;
import java.util.stream.Stream;

public class Geometry {
    static void main(String[] args) {
        //функциональное программирование - Supplier
        Supplier<Square> randomSquare = () ->
                new Square(new Random().nextDouble(100.0));
        var squares = Stream.generate(randomSquare).limit(5);

//        var squares = List.of(new Square(3.0), new Square(5.0), new Square(7.0));

        //использование функционального программирования - Consumer
//        Consumer<Square> print =  (square) -> {
//              Square.printArea(square);
//              Square.printPerimeter(square);
//        };
//        squares.forEach(print);

        //сокращаем код, так как параметр (square) только 1, и функция внутри фигур скобок тоже 1
        //добавили peek(), можно использовать с потоками, так как данные передаются в следующую функ-ию
        //в конце работы с потоком обязательно должен находиться "активный" потребитель, напр. forEach
        squares.peek(Square::printPerimeter).forEach(Square::printArea);
    }
}
