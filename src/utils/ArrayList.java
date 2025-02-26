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
        this(DEFAULT_CAPACITY);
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
        checkCapacity(size + otherList.size());

        for (int i = 0; i < otherList.size(); i++) {
            add(otherList.get(i));
        }

        return size > orgSize;
    }

    private void checkIndex(int index){
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index is out of bounds: " + index);
        }
    }

    public void clear(){
        Arrays.fill(data, 0, size, null);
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
    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof ArrayList<?> otherList)) return false;

        if (this.size != otherList.size) return false;

        for (int i = 0; i < size; i++) {
            if (!this.data[i].equals(otherList.data[i])) {
                return false;
            }
        }
        return true;
    }

    public E get(int index){
        if(index >= size){
            throw new IndexOutOfBoundsException();
        }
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
        if(index >= size){
            throw new IndexOutOfBoundsException();
        }
        checkIndex(index);
        E removedItem = data[index];
        data[index] = null;
        shiftLeft(index);
        size--;
        return removedItem;
    }

    public boolean remove(E item){
        for (int i = 0; i < size; i++) {
            if (data[i].equals(item)) {
                shiftLeft(i);
                data[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }
    public boolean removeAll(List<E> otherList){
        int orgSize = size;
        for (int i = 0; i < otherList.size(); i++) {
            E itemToRemove = otherList.get(i);
            for (int j = 0; j < size; j++) {
                if (data[j].equals(itemToRemove)) {
                    remove(j);
                    j--;
                }
            }
        }
        return size < orgSize;
    }

    private void resize(int capacity){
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

        for (int i = size; i > index; i--) {
               data[i] = data[i - 1];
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
