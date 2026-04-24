package queueModule;


import java.util.NoSuchElementException;

/*
*el primero que ingresó es el primero en salir.
FIFO - Agrego al final y saco desde el principio.
 */
public class SimpleArrayQueue <E> implements SimpleQueue<E> {
    private static final int DEFAULT_CAPACITY = 4;
    private E[] array;
    private int size;

    public SimpleArrayQueue(){
        this.array = (E[]) new Object[DEFAULT_CAPACITY];
        this.size = 0;
    }


    public void resize(){
        int currentCapacity = array.length;
        E[] newArray = (E[]) new Object[currentCapacity * 2];
        for (int i=0; i<size; i++){
            newArray[i] = array[i];
        }
        this.array = newArray;
    }

    private void validateSize(int newSize){
        if (newSize > array.length){
            resize();
        }
    }


    //Siempre agrego al final
    @Override
    public void enqueue(E element) {
        validateSize(size+1);
        array[size] = element;
        size++;
    }


    //Tengo que eliminar el primero y actualizar el indice de todos los elementos. Esto no parece ser eficiente/escalable
    @Override
    public E dequeue() {
        E removed = null;

        if (!isEmpty()){
            removed = array[0];
            for (int i=1; i<size; i++){
                array[i-1] = array[i];
            }
            array[size-1] = null;
            size--;
        } else {
            System.out.println("No hay elementos a remover.");
            throw new NoSuchElementException();
        }
        return removed;
    }

    @Override
    public E peek() {
        if (!isEmpty()){
            return array[0];
        } else {
            System.out.println("No hay elementos.");
            throw new NoSuchElementException();
        }

    }

    @Override
    public void clear() {
        if (!isEmpty()){
            for (int i=0; i <size; i++){
                array[i] = null;
            }
        size = 0;
        System.out.println("Lista vaciada exitosamente");
        } else {
            System.out.println("No habia nada para eliminar. Lista vacia.");
        }
    }

    @Override
    public int size() {
        return this.size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }
}
