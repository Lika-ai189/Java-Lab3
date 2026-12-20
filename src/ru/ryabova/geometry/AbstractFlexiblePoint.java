package ru.ryabova.geometry;

public abstract class AbstractFlexiblePoint {
    protected String color;
    protected String time;

    public AbstractFlexiblePoint(String color, String time) {
        this.color = color;
        this.time = time;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    protected abstract String getCoordinatesString();

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Точка в координате " + getCoordinatesString());
        if (time != null && !time.isEmpty()) {
            sb.append(" в ").append(time);
        }
        if (color != null && !color.isEmpty()) {
            sb.append(", ").append(color).append(" цвета");
        }
        return sb.toString();
    }
}