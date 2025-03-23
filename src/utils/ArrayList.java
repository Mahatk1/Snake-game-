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
    /**
     * Constructs an ArrayList by copying elements from another list.
     *
     * @param otherList the list whose elements are to be copied into this list
     * @throws NullPointerException if {@code otherList} is null
     * @throws IllegalArgumentException if the capacity needed exceeds the allowed limit
     */
    public ArrayList(List<E> otherList){
        this(DEFAULT_CAPACITY);
        checkCapacity(otherList.size());
        addAll(otherList);
    }
    /**
     * Adds the specified item to the end of the list.
     *
     * @param item the element to be added to the list
     * @return {@code true} if the element was successfully added, {@code false} otherwise
     * @throws IllegalArgumentException if the capacity needed exceeds the allowed limit
     */
    public boolean add(E item){
        int orgSize = size;
        checkCapacity(size + 1);
        data[size] = item;
        size++;
        return size == orgSize + 1;
    }
    /**
     * Adds all elements from the specified list to this list.
     *
     * @param otherList the list containing elements to be added
     * @return {@code true} if at least one element was added, {@code false} otherwise
     * @throws NullPointerException if {@code otherList} is null
     * @throws IllegalArgumentException if the capacity needed exceeds the allowed limit
     */
    public boolean addAll(List<E> otherList){
        int orgSize = size;
        checkCapacity(size + otherList.size());

        for (int i = 0; i < otherList.size(); i++) {
            add(otherList.get(i));
        }

        return size > orgSize;
    }
    /**
     * Inserts the specified item at the specified index in the list.
     * Shifts the element currently at that position and any subsequent elements to the right.
     *
     * @param index the index at which the item should be inserted
     * @param item the element to be inserted
     * @throws IndexOutOfBoundsException if {@code index} is out of range (index < 0 || index > size)
     * @throws IllegalArgumentException if the capacity needed exceeds the allowed limit
     */

    public void add(int index, E item){
        checkIndex(index);
        checkCapacity(size + 1);
        shiftRight(index);
        data[index] = item;
        size++;
    }
    /**
     * Removes all elements from the list, resetting its size to zero.
     * The underlying array remains allocated but is cleared by setting all elements to {@code null}.
     */
    public void clear(){
        Arrays.fill(data, 0, size, null);
        size = 0;
    }
    /**
     * Checks if the given index is within the valid range for the list.
     *
     * @param index the index to check
     * @throws IndexOutOfBoundsException if the index is out of range (index < 0 || index > size)
     */
    private void checkIndex(int index){
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index is out of bounds: " + index);
        }
    }
    /**
     * Checks if the list contains the specified item.
     *
     * @param item the element to check for in the list
     * @return {@code true} if the item is found, {@code false} otherwise
     */
        public boolean contains(E item){
            for(int index = 0; index < size; index++){
                if(data[index].equals(item)){
                    return true;
                }
            }
            return false;
        }

    /**
     * Ensures that the list has sufficient capacity to accommodate the specified minimum capacity.
     * If the current array is not large enough, it resizes to a larger capacity.
     *
     * @param minCapacity the minimum required capacity
     */
    public void checkCapacity(int minCapacity){
        if(minCapacity > data.length){
            int newCapacity = Math.max(minCapacity, 2 * data.length + 1);
            resize(newCapacity);
        }
    }
    /**
     * Compares this list with the specified object for equality.
     * Two lists are considered equal if they have the same size and contain the same elements in the same order.
     *
     * @param obj the object to be compared for equality with this list
     * @return {@code true} if the specified object is equal to this list, {@code false} otherwise
     */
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
    /**
     * Retrieves the element at the specified index in the list.
     *
     * @param index the index of the element to retrieve
     * @return the element at the specified index
     * @throws IndexOutOfBoundsException if {@code index} is out of range (index < 0 || index >= size)
     */
    public E get(int index){
        if(index >= size){
            throw new IndexOutOfBoundsException();
        }
        return data[index];
    }
    /**
     * Checks if the list is empty.
     *
     * @return {@code true} if the list contains no elements, {@code false} otherwise
     */
    public boolean isEmpty(){
        return size == 0;
    }
    /**
     * Returns the index of the first occurrence of the specified item in the list.
     * If the item is not found, it returns -1.
     *
     * @param item the element to search for
     * @return the index of the first occurrence of the item, or -1 if the item is not found
     */
    public int indexOf(E item){
        for(int index = 0; index < size; index++){
            if(data[index].equals(item)){
                return index;
            }
        }
        return -1;
    }
    /**
     * Removes the element at the specified index from the list.
     * Shifts any subsequent elements to the left and reduces the size of the list.
     *
     * @param index the index of the element to be removed
     * @return the element that was removed from the list
     * @throws IndexOutOfBoundsException if {@code index} is out of range (index < 0 || index >= size)
     */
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
    /**
     * Removes the first occurrence of the specified item from the list.
     * Shifts any subsequent elements to the left and reduces the size of the list.
     *
     * @param item the element to be removed
     * @return {@code true} if the item was found and removed, {@code false} otherwise
     */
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
    /**
     * Removes all occurrences of elements present in the specified list from this list.
     * It iterates over the elements of the other list and removes each matching element from this list.
     *
     * @param otherList the list containing elements to be removed from this list
     * @return {@code true} if at least one element was removed, {@code false} otherwise
     */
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
    /**
     * Resizes the underlying array to the specified capacity.
     * Copies the current elements into the new array.
     *
     * @param capacity the new capacity of the array
     */
    private void resize(int capacity){
        data = Arrays.copyOf(data, capacity);
    }
    /**
     * Returns the number of elements in the list.
     *
     * @return the number of elements in the list
     */
    public int size(){
        return size;
    }
    /**
     * Shifts all elements in the list to the left starting from the specified index.
     * This method moves each element one position to the left, overwriting the element at the specified index.
     *
     * @param index the index from which to start shifting elements
     */
    private void shiftLeft(int index){
        for(int i = index; i < size - 1; i++){
            data[i] = data[i + 1];
        }
    }
    /**
     * Shifts all elements in the list to the right starting from the specified index.
     * This method moves each element one position to the right, making room for a new element at the specified index.
     *
     * @param index the index from which to start shifting elements
     */
    private void shiftRight(int index){

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
    }
    /**
     * Replaces the element at the specified index with the given item.
     * Returns the element previously at the specified index.
     *
     * @param index the index of the element to replace
     * @param item the element to be stored at the specified index
     * @return the element previously at the specified index
     * @throws IndexOutOfBoundsException if {@code index} is out of range (index < 0 || index >= size)
     */
    public E set(int index, E item){
        checkIndex(index);
        E replacedItem = data[index];
        data[index] = item;
        return replacedItem;
    }
    /**
     * Returns a string representation of the list. The string representation consists of a list of the elements in
     * the list, enclosed in square brackets. Elements are separated by commas. If the list is empty, it returns "[]".
     *
     * @return a string representation of the list
     */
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
