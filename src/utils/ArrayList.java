package utils;

import java.util.Arrays;

public class ArrayList<E> implements List<E> {
    public static final int DEFAULT_CAPACITY = 10;

    private E[] data;
    private int size;

    public ArrayList(){
        this(DEFAULT_CAPACITY);
    }
    @SuppressWarnings("unchecked")
    public ArrayList(int capacity){
        if(capacity < 0){
            throw new IllegalArgumentException("Capacity can not be negative: " + capacity);
        }
        data = ((E[]) new Object[capacity]);
        size = 0;
    }

    public ArrayList(List<E> otherList){
        checkCapacity(otherList.size());
        addAll(otherList);
    }

    public boolean add(E item){
        int orgSize = size;
        checkCapacity(size + 1);
        data[size] = item;
        size++;
        return size == orgSize + 1;
    }

    public void add(int index, E item){
        checkIndex(index);
        checkCapacity(size + 1);
        shiftRight(index);
        data[index] = item;
        size++;
    }

    public boolean addAll(List<E> otherList){
        int orgSize = size;
        checkCapacity(data.length + otherList.size() + 1);
        for(int index = size; index < data.length; index++){
            add(otherList.get(index));
        }
        return orgSize < size;
    }

    private void checkIndex(int index){
        if(index >= size || index < 0){
            throw new IndexOutOfBoundsException("Index is out of bound: " + index);
        }
    }

    public void clear(){
        for(int index = 0; index < size; index++){
            data[index] = null;

        }
        size = 0;
    }

    public boolean contains(E item){
        for(int index = 0; index < size; index++){
            if(data[index].equals(item)){
                return true;
            }
        }
        return false;
    }


    public void checkCapacity(int minCapacity){
        if(minCapacity > data.length){
            int newCapacity = Math.max(minCapacity, 2 * data.length + 1);
            resize(newCapacity);
        }
    }

    public boolean equals(Object obj){
        return false;
    }

    public E get(int index){
        checkIndex(index);
        return data[index];
    }

    public int indexOf(E item){
        for(int index = 0; index < size; index++){
            if(data[index].equals(item)){
                return index;
            }
        }
        return -1;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public E remove(int index){
        checkIndex(index);
        E removedItem = data[index];
        data[index] = null;
        shiftLeft(index);
        size--;
        return removedItem;
    }

    public boolean remove(E item){
        int index = indexOf(item);
        checkIndex(index);
        shiftLeft(index);
        data[size - 1] = null;
        size--;
        return true;
    }
    public boolean removeAll(List<E> otherList){

        return false;
    }

    private void resize(int capacity){

//            E[] copiedArray = ((E[]) new Object[capacity]);
//
//            for(int index = 0; index < data.length; index++){
//                copiedArray[index] = data[index];
//            }
//
//            data = copiedArray;
        data = Arrays.copyOf(data, capacity);

    }

    public E set(int index, E item){
        checkIndex(index);
        E replacedItem = data[index];
        data[index] = item;
        return replacedItem;
    }

    private void shiftLeft(int index){
        for(int i = index; i < size - 1; i++){
            data[i] = data[i + 1];
        }
    }

    private void shiftRight(int index){
        E currentItem = data[index];
        E nextItem = null;

        for(int i = index; i < size - 1; i++){
            nextItem = data[i + 1];
            data[i + 1] = currentItem;
            currentItem = nextItem;
        }
    }

    public int size(){
        return size;
    }

    public String toString(){
        if(isEmpty()){
            return "[]";
        }else {
            StringBuilder result = new StringBuilder("[" + data[0]);
            for (int i = 1; i < size; i++) {
                result.append(", ").append(data[i]);
            }
            return result.append("]").toString();
        }
    }

}
