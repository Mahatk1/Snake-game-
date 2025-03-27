package utils;

import java.util.EmptyStackException;

public class MyStack<E> {

    // Data Field
    Node<E> first;
    Node<E> last;

    int size;

    // Constructor
    public MyStack() {

        this.last = null;
        this.first = null;
        this.size = 0;
    }


    private E detach() {
        Node<E> nodeToRemove = last;

        E deletedItem = nodeToRemove.data;

        last = last.next;

        nodeToRemove.next = null;


        return deletedItem;
    }

    public boolean isEmpty() {
        return last == null && size == 0;
    }


    public E pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }

        E detachedNode = detach();
        size--;
        return detachedNode;
    }


    public E peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        } else {
            return last.data;
        }
    }


    public int size() {
        return size;
    }


    //created Last in First out method
    public E push(E item) {
        Node<E> newNode = new Node<>(item, last);


        last = newNode;

        if (isEmpty()) {
            first = newNode;
        }

        //update size
        size++;
        return last.data;
    }


    public String toString() {
        if (isEmpty()) {
            return "[]";
        } else {
            ArrayList<E> list = new ArrayList<>(size);
            for (Node<E> node = last; node != null; node = node.next) {
                list.add(0, node.data);
            }

            return list.toString();
        }
    }

    //static inner class

    public static class Node<E> {
        E data;
        Node<E> next;

        public Node(E data, Node<E> next) {
            this.next = next;
            this.data = data;
        }
    }
}