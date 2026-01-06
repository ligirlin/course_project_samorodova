package ru.stepup.course_project_samorodova;

import java.io.File;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Линия 1: через две Точки {1;3} и {5;8}
        Point p1 = new Point(1, 3);
        Point p2 = new Point(5, 8);
        Line line1 = new Line(p1, p2);

        // Линия 2: через четыре числа (например, те же координаты)
        Line line2 = new Line(1, 3, 5, 8);

        // Линия 3: произвольная (например, от 0,0 до 3,4)
        Line line3 = new Line(0, 0, 3, 4);

        // Вывод результатов
        System.out.println(line1.toString());
        System.out.println("Длина линии 3: " + line3.getLength());
    }
}


