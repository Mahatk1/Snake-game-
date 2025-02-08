package utils;

public interface List <E>{
    public boolean add(E item);
    public void add(int index, E item);
    public boolean addAll(List<E> otherList);

    public void addFirst(E item);
    public void clear();

    public boolean contains(E item);

    public E get(int index);

    public E getFirst();

    public E getLast();


    public int indexOf(E item);

    public boolean isEmpty();

    public E remove(int index);

    public E removeFirst();

    public E removeLast();

    public boolean removeAll(List<E> otherList);

    public E set(int index, E item);

    public int size();
}
