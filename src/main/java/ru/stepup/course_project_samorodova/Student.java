package ru.stepup.course_project_samorodova;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Student {
    private final String name;
    private final List<Integer> grades;

    // Конструктор с именем
    public Student(String name) {
        this(name, new Integer[]{});
    }

    // Конструктор с именем и набором оценок
    public Student(String name, Integer... initialGrades) {
        this.name = name;
        this.grades = new ArrayList<>();
        if (initialGrades != null) {
            for (int grade : initialGrades) {
                addGrade(grade);
            }
        }
    }

    // Добавление оценки с проверкой диапазона
    public void addGrade(int grade) {
        if (grade >= 2 && grade <= 5) {
            this.grades.add(grade);
        } else {
            throw new IllegalArgumentException("Оценка должна быть в диапазоне от 2 до 5. Получено: " + grade);
        }
    }

    // Возврат копии списка (инкапсуляция), чтобы нельзя было удалить оценки извне
    public List<Integer> getGrades() {
        return new ArrayList<>(this.grades);
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name + ": " + grades.toString();
    }
}
