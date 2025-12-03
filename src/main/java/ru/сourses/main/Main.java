package ru.сourses.main;

import ru.сourses.geometry.Point;
import ru.сourses.geometry.PolyLine;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(1, 2);
        Point p2 = new Point(3, 4);
        Point p3 = new Point(5, 6);
        new PolyLine(p1, p2, p3);
        System.out.println("Длина ломанной: " + PolyLine.length());
    }
}
