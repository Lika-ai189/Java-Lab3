package ru.ryabova.geometry;

import java.util.Arrays;

public class Square {
    private Point2D topLeft;
    private int side;

    public Square(Point2D topLeft, int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата должна быть положительной");
        }
        this.topLeft = topLeft.clone();
        this.side = side;
    }

    public Square(int x, int y, int side) {
        this(new Point2D(x, y), side);
    }

    public Point2D getTopLeft() {
        return topLeft.clone();
    }

    public int getSide() {
        return side;
    }

    public void setSide(int side) {
        if (side <= 0) {
            throw new IllegalArgumentException("Сторона квадрата должна быть положительной");
        }
        this.side = side;
    }

    public Polyline getPolyline() {
        int x = topLeft.getX();
        int y = topLeft.getY();
        return new Polyline(Arrays.asList(
                new Point2D(x, y),
                new Point2D(x + side, y),
                new Point2D(x + side, y + side),
                new Point2D(x, y + side)
        ));
    }

    @Override
    public String toString() {
        return "Квадрат в точке " + topLeft + " со стороной " + side;
    }
}