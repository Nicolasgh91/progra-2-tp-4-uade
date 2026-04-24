package listModule;

//No hace falta poner abstract (las interfaces ya son abstractas por defecto)
//No hace falta poner public en los métodos (también es por defecto), pero la consigna lo pide
public interface SimpleList<E> {
    public boolean add(E element);
    public void add(int index, E element);
    public E remove(int index);
    public boolean remove(Object object);
    public void clear();
    public boolean contains(Object object);
    public E get(int index);
    public E set(int index, E element);
    public int size();
    public boolean isEmpty();
}