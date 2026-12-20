package ru.ryabova.geometry;

import java.util.ArrayList;
import java.util.List;

public class Polyline {
    private final List<Point2D> points = new ArrayList<>();

    public Polyline(Point2D... points) {
        if (points != null) {
            for (Point2D point : points) {
                this.points.add(point.clone());
            }
        }
    }

    public Polyline(List<Point2D> points) {
        if (points != null) {
            for (Point2D point : points) {
                this.points.add(point.clone());
            }
        }
    }

    public List<Point2D> getPoints() {
        List<Point2D> result = new ArrayList<>();
        for (Point2D point : points) {
            result.add(point.clone());
        }
        return result;
    }

    public void setPoint(int index, Point2D point) {
        if (index < 0 || index >= points.size()) {
            throw new IndexOutOfBoundsException("Неверный индекс: " + index);
        }
        points.set(index, point.clone());
    }

    public double getLength() {
        double total = 0;
        for (int i = 0; i + 1 < points.size(); i++) {
            total += points.get(i).distanceTo(points.get(i + 1));
        }
        return total;
    }

    @Override
    public String toString() {
        return "Линия " + points;
    }
}