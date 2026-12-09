package ru.stqa.testqa.geometry;

import ru.stqa.geometry.figures.Rectangle;
import ru.stqa.geometry.figures.Square;

import java.util.List;
import java.util.function.Consumer;

public class Geometry {
    static void main(String[] args) {
        var squares = List.of(new Square(3.0), new Square(5.0), new Square(7.0));
//        for(var square : squares) {
//            Square.printSquareArea(square);
//        }

        //использование функционального программирования
//        Consumer<Square> print =  (square) -> {
//            Square.printSquareArea(square);
//        };
//        squares.forEach(print);

        //сокращаем код, так как параметр (square) только 1, и функция внутри фигур скобок тоже 1
        squares.forEach(Square::printSquareArea);
    }
}
