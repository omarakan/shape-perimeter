package models;

public class Point {
    private double x;
    private double y;

    // конструктор с обоими параметрами
    public Point(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getX() { return x; }
    public double getY() { return y; }

    // расстояние от текущей точки до dest
    public double distance(Point dest) {
        double dx = dest.x - this.x;
        double dy = dest.y - this.y;
        return Math.sqrt(dx * dx + dy * dy);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
