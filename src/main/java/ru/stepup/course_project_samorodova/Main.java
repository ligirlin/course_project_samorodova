package ru.stepup.course_project_samorodova;

import java.io.File;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Point coord1=new Point(1,3);
        Point coord2=new Point(1,3);
        Point coord3=new Point(5,8);

        System.out.println("Точка 1: " + coord1.toString());
        System.out.println("Точка 2: " + coord2.toString());
        System.out.println("Точка 3: " + coord3.toString());

        boolean comparison1 = coord1.equals(coord3);
        boolean comparison2 = coord2.equals(coord3);
        boolean comparison3 = coord1.equals(coord2);

        System.out.println("Сравнение coord1 и coord3 (coord1.equals(coord3)): " + comparison1);
        System.out.println("Сравнение coord2 и coord3 (coord2.equals(coord3)): " + comparison2);
        System.out.println("Сравнение coord1 и coord2 (coord1.equals(coord2)): " + comparison3);


    }
}
