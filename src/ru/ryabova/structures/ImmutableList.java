package ru.ryabova.structures;

import java.util.Arrays;

public class ImmutableList {
    private final int[] data;

    public ImmutableList(int[] array) {
        if (array == null) {
            throw new IllegalArgumentException("Массив не может быть null");
        }
        data = Arrays.copyOf(array, array.length);
    }

    public ImmutableList(Integer... values) {
        if (values == null) {
            throw new IllegalArgumentException("Список не может быть null");
        }
        data = new int[values.length];
        for (int i = 0; i < values.length; i++) {
            data[i] = values[i];
        }
    }

    public ImmutableList(ImmutableList other) {
        if (other == null) {
            throw new IllegalArgumentException("Копируемый список не может быть null");
        }
        data = Arrays.copyOf(other.data, other.data.length);
    }

    public int get(int index) {
        checkIndex(index);
        return data[index];
    }

    public void set(int index, int value) {
        checkIndex(index);
        data[index] = value;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= data.length) {
            throw new IndexOutOfBoundsException("Индекс " + index + " вне диапазона");
        }
    }

    public boolean isEmpty() {
        return data.length == 0;
    }

    public int size() {
        return data.length;
    }

    public int[] toArray() {
        return Arrays.copyOf(data, data.length);
    }

    @Override
    public String toString() {
        return Arrays.toString(data);
    }
}