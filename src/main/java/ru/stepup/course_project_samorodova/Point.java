package ru.stepup.course_project_samorodova;

public class Point {
   private int x;
  private   int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Point point = (Point) obj;
        return x == point.x && y == point.y;
    }

}




////Создайте
////класс Точка, расположенную на двумерной плоскости, которая описывается:
////
////Координата Х: число
////Координата Y: число
////При создании требует указать обе координаты
////Может возвращать текстовое представление вида “{X;Y}”
////Далее
////необходимо создать три объекта точки: {1;3} {1;3} {5;8}
////
////Выведите на
////экран текстовое представление этих точек и результат сравнения точек между
////собой. Убедитесь, что оба сравнения дали false.