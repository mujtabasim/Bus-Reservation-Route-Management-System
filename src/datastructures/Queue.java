
package datastructures;

public class Queue<T> {

    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int size;

    public Queue() {
        front = null;
        rear = null;
        size = 0;
    }

    // Add an element to the rear
    public void enqueue(T data) {

        Node<T> newNode = new Node<>(data);

        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        size++;
    }

    // Remove and return the front element
    public T dequeue() {

        if (isEmpty()) {
            return null;
        }

        T removedData = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        size--;

        return removedData;
    }

    // Return the front element without removing it
    public T peek() {

        if (isEmpty()) {
            return null;
        }

        return front.data;
    }

    // Check whether the queue is empty
    public boolean isEmpty() {
        return front == null;
    }

    // Return the number of elements
    public int size() {
        return size;
    }

    // Display all elements
    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is empty.");
            return;
        }

        Node<T> current = front;

        while (current != null) {

            System.out.println(current.data);

            current = current.next;
        }

    }
    public boolean contains(T value) {

        Node<T> current = front;

        while (current != null) {

            if (current.data.equals(value)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    public boolean remove(T value) {
        Node<T> previous = null;
        Node<T> current = front;

        while (current != null) {
            if (current.data.equals(value)) {
                if (previous == null) {
                    front = current.next;
                } else {
                    previous.next = current.next;
                }
                if (current == rear) {
                    rear = previous;
                }
                size--;
                return true;
            }
            previous = current;
            current = current.next;
        }
        return false;
    }

    public java.util.List<T> toList() {
        java.util.List<T> elements = new java.util.ArrayList<>(size);
        Node<T> current = front;
        while (current != null) {
            elements.add(current.data);
            current = current.next;
        }
        return java.util.Collections.unmodifiableList(elements);
    }
}
