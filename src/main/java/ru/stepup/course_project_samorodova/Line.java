package ru.stepup.course_project_samorodova;

public class Line {
    private Point start;
    private Point end;

    // Конструктор с указанием двух Точек
    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    // Конструктор с указанием четырех целых чисел
    public Line(int x1, int y1, int x2, int y2) {
        this.start = new Point(x1, y1);
        this.end = new Point(x2, y2);
    }

    // Метод для получения длины линии

    public double getLength() {
        int dx = end.getX() - start.getX();
        int dy = end.getY() - start.getY();
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "Линия от " + start.toString() + " до " + end.toString();
    }
}