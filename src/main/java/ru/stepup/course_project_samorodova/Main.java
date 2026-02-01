package ru.stepup.course_project_samorodova;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Амелия", 5, 4);
        student.addGrade(3);

        System.out.println(student); // Амелия: [5, 4, 3]
    }
}

