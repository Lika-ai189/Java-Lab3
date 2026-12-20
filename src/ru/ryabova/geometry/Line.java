package ru.ryabova.geometry;

import java.util.Objects;

public class Line implements Cloneable {
    private Point2D start;
    private Point2D end;

    public Line(Point2D start, Point2D end) {
        this.start = start.clone();
        this.end = end.clone();
    }

    public Line(int x1, int y1, int x2, int y2) {
        this(new Point2D(x1, y1), new Point2D(x2, y2));
    }

    public Point2D getStart() {
        return start.clone();
    }

    public void setStart(Point2D start) {
        this.start = start.clone();
    }

    public void setStartCoordinates(int x, int y) {
        this.start = new Point2D(x, y);
    }

    public Point2D getEnd() {
        return end.clone();
    }

    public void setEnd(Point2D end) {
        this.end = end.clone();
    }

    public void setEndCoordinates(int x, int y) {
        this.end = new Point2D(x, y);
    }

    public double getLength() {
        return start.distanceTo(end);
    }

    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Line)) {
            return false;
        }
        Line other = (Line) obj;
        return Objects.equals(start, other.start) && Objects.equals(end, other.end);
    }

    @Override
    public Line clone() {
        return new Line(start.clone(), end.clone());
    }
}