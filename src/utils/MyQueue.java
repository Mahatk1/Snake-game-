package utils;

import java.util.NoSuchElementException;


public class MyQueue<E> {

    // Data Fields
    Node<E> first;
    Node<E> last;

    int size;

    // Constructor

    public MyQueue() {
        first = null;
        last = null;
        size = 0;
    }


    public boolean add(E item) {
        append(item);
        size++;
        return true;
    }


    private void append(E item) {
        Node<E> back = last;

        Node<E> newNode = new Node<>(item);

        last = newNode;

        if (isEmpty()) {
            first = newNode;
        } else {
            back.next = newNode;
        }
    }


    private E detach() {
        Node<E> nodeToRemove = first;
        E deletedItem = nodeToRemove.data;

        first = first.next;

        nodeToRemove.next = null;      //detach
        return deletedItem;
    }


    public boolean isEmpty() {
        return first == null && size == 0;
    }


    public E peek() {
        if (isEmpty()) {
            return null;
        }
        return first.data;
    }


    public E remove() {
        if (isEmpty()) {
            {
                throw new NoSuchElementException("Can not remove from an empty queue");
            }
        }


        E removedItem = detach();


        size--;

        return removedItem;
    }


    public int size() {
        return size;
    }

    public String toString() {
        if (isEmpty()) {
            return "[]";
        } else {
            StringBuilder result = new StringBuilder("[" + first.data);
            for (Node<E> node = first.next; node != null; node = node.next) {
                result.append(", ").append(node.data);
            }
            return result + "]";
        }
    }


    //static inner class

    public static class Node<E> {
        E data;
        Node<E> next;

        public Node(E data) {
            this(data, null);
        }

        public Node(E data, Node<E> next) {
            this.next = next;
            this.data = data;
        }
    }
}

