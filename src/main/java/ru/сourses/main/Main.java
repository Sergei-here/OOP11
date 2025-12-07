package ru.сourses.main;

import java.awt.*;

public class Main {
    public static void main(String[] args) {
        Point p1 = new Point(1, 2); //доступен по простому имени
        System.out.println("Выводим x и y: " + p1.x);
        System.out.println("Выводим x и y: " + p1.y);
        System.out.println("Выводим x и y: " + p1);
    }
}
