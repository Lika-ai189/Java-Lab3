package ru.ryabova.geometry;

public class FlexiblePoint extends AbstractFlexiblePoint {
    private Integer x;
    private Integer y;
    private Integer z;

    public FlexiblePoint(int x, String color, String time) {
        super(color, time);
        this.x = x;
    }

    public FlexiblePoint(int x, int y, String color, String time) {
        super(color, time);
        this.x = x;
        this.y = y;
    }

    public FlexiblePoint(int x, int y, int z, String color, String time) {
        super(color, time);
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public Integer getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public Integer getZ() {
        return z;
    }

    public void setZ(int z) {
        this.z = z;
    }

    @Override
    protected String getCoordinatesString() {
        if (z != null) {
            return "{" + x + "," + y + "," + z + "}";
        }
        if (y != null) {
            return "{" + x + "," + y + "}";
        }
        return String.valueOf(x);
    }
}