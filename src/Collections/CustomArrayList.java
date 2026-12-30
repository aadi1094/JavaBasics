package Collections;

import java.util.Arrays;

class MyArrayList<E> {
    private Object[] data = new Object[10]; // the slots
    private int size = 0;                   // how many are filled

    public void add(E e) {
        if (size == data.length) {                       // full?
            data = Arrays.copyOf(data, data.length * 2); // get a bigger array
        }
        data[size] = e;   // put in the next empty slot
        size++;
    }

    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) data[index];
    }

    public E remove(int index) {
        E removed = get(index);              // save it (also checks index)
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];           // move each one left
        }
        size--;
        data[size] = null;                   // clear the leftover last slot
        return removed;
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }
}

public class CustomArrayList {
    public static void main(String[] args) {
        MyArrayList<Integer> list = new MyArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        list.display();                      // 10 20 30 40
        System.out.println(list.get(1));     // 20
        System.out.println(list.remove(1));  // 20
        list.display();                      // 10 30 40
    }
}
